package com.md.drone.config;

import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.realm.text.IniRealm;
import org.apache.shiro.spring.LifecycleBeanPostProcessor;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Apache Shiro 安全过滤器链与 {@link SecurityManager} 配置（演示用 Ini 账户）。
 */
@Configuration
@Order(1)
public class ShiroConfig {

    private static final String INI_PATH = "classpath:shiro.ini";

    /**
     * 供 Shiro 在 Spring 中完成生命周期管理。
     *
     * @return Shiro 生命周期后处理器
     */
    @Bean
    public static LifecycleBeanPostProcessor shiroLifecycleBeanPostProcessor() {
        return new LifecycleBeanPostProcessor();
    }

    /**
     * 构建与 Web 集成的安全管理器，绑定 IniRealm 用户/角色信息。
     *
     * @return Web 用安全管理器
     */
    @Bean
    public SecurityManager securityManager() {
        DefaultWebSecurityManager manager = new DefaultWebSecurityManager();
        IniRealm iniRealm = new IniRealm(INI_PATH);
        manager.setRealm(iniRealm);
        return manager;
    }

    /**
     * 注册 Shiro 过滤器，声明匿名资源与需认证路径。
     *
     * @param securityManager 安全管理器
     * @return Shiro 过滤器工厂
     */
    @Bean
    public ShiroFilterFactoryBean shiroFilterFactoryBean(SecurityManager securityManager) {
        ShiroFilterFactoryBean factoryBean = new ShiroFilterFactoryBean();
        factoryBean.setSecurityManager(securityManager);
        factoryBean.setLoginUrl("/login");
        factoryBean.setSuccessUrl("/drone");
        Map<String, String> chain = new LinkedHashMap<String, String>();
        chain.put("/static/**", "anon");
        chain.put("/webjars/**", "anon");
        chain.put("/login", "anon");
        chain.put("/error", "anon");
        chain.put("/logout", "logout");
        chain.put("/**", "authc");
        factoryBean.setFilterChainDefinitionMap(chain);
        return factoryBean;
    }
}
