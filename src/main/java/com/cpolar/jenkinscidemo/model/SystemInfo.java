package com.cpolar.jenkinscidemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 系统信息模型
 * 
 * @author cpolar
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SystemInfo {
    
    private String name;
    private String version;
    private String author;
}