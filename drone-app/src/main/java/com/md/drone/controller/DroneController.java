package com.md.drone.controller;

import com.md.drone.domain.Drone;
import com.md.drone.service.DroneService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

/**
 * 无人机 Thymeleaf 页面用例：列表、详情、表单的增删改查。
 */
@Controller
@RequestMapping("/drone")
public class DroneController {

    private final DroneService droneService;

    /**
     * @param droneService 用例服务
     */
    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    /**
     * 按名称（可选）列出无人机。
     *
     * @param name  搜索关键字
     * @param model 模型
     * @return 列表视图
     */
    @GetMapping
    public String list(@RequestParam(value = "name", required = false) String name, Model model) {
        List<Drone> list = droneService.listByName(name);
        model.addAttribute("drones", list);
        model.addAttribute("name", name);
        return "drone/list";
    }

    /**
     * 新建表单。
     *
     * @param model 模型
     * @return 视图名
     */
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("form", new DroneForm());
        model.addAttribute("edit", Boolean.FALSE);
        return "drone/form";
    }

    /**
     * 创建并持久化，成功后跳转至详情页。
     *
     * @param form       绑定表单
     * @param binding   校验结果
     * @param model     模型
     * @param ra        重定向属性
     * @return 视图或重定向
     */
    @PostMapping
    public String create(@Valid DroneForm form, BindingResult binding, Model model, RedirectAttributes ra) {
        if (binding.hasErrors()) {
            model.addAttribute("form", form);
            model.addAttribute("edit", Boolean.FALSE);
            return "drone/form";
        }
        Drone saved = droneService.create(form);
        ra.addFlashAttribute("message", "已创建");
        return "redirect:/drone/" + saved.getId();
    }

    /**
     * 单条详情。
     *
     * @param id    主键
     * @param model 模型
     * @return 详情视图
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable("id") long id, Model model) {
        Drone d = droneService.getByIdOrThrow(id);
        model.addAttribute("drone", d);
        return "drone/detail";
    }

    /**
     * 编辑表单预填。
     *
     * @param id    主键
     * @param model 模型
     * @return 编辑视图
     */
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable("id") long id, Model model) {
        Drone d = droneService.getByIdOrThrow(id);
        DroneForm f = toForm(d);
        model.addAttribute("form", f);
        model.addAttribute("droneId", id);
        model.addAttribute("edit", Boolean.TRUE);
        return "drone/form";
    }

    /**
     * 更新记录。
     *
     * @param id    主键
     * @param form  表单
     * @param binding 校验
     * @param model 模型
     * @return 重定向
     */
    @PostMapping("/{id}")
    public String update(@PathVariable("id") long id, @Valid DroneForm form, BindingResult binding, Model model) {
        if (binding.hasErrors()) {
            model.addAttribute("form", form);
            model.addAttribute("droneId", id);
            model.addAttribute("edit", Boolean.TRUE);
            return "drone/form";
        }
        Drone d = droneService.update(id, form);
        return "redirect:/drone/" + d.getId();
    }

    /**
     * 删除后回到列表。
     *
     * @param id 主键
     * @param ra 重定向属性
     * @return 重定向
     */
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") long id, RedirectAttributes ra) {
        droneService.delete(id);
        ra.addFlashAttribute("message", "已删除");
        return "redirect:/drone";
    }

    private static DroneForm toForm(Drone d) {
        DroneForm f = new DroneForm();
        f.setName(d.getName());
        f.setModel(d.getModel());
        f.setSerialNo(d.getSerialNo());
        f.setRemark(d.getRemark());
        f.setRegenerateAttributes(Boolean.FALSE);
        return f;
    }
}
