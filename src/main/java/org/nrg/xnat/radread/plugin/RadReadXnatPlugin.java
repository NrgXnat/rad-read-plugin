/*
 * cnda-radread-plugin: org.nrg.xnat.radread.plugin.RadReadXnatPlugin
 * XNAT http://www.xnat.org
 * Copyright (c) 2016, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.xnat.radread.plugin;

import lombok.extern.slf4j.Slf4j;
import org.nrg.framework.annotations.XnatDataModel;
import org.nrg.framework.annotations.XnatPlugin;
import org.nrg.xdat.bean.RadRadiologyreaddataBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@XnatPlugin(
        value = "radreadPlugin",
        name = "XNAT 1.7 Rad Read Plugin",
        description = "Datatype definition for Radiology Reads as image assessors",
        entityPackages = "org.nrg.xnat.radread",
        version = "",
        dataModels = {@XnatDataModel(
                value = RadRadiologyreaddataBean.SCHEMA_ELEMENT_NAME,
                singular = "Radiology Read",
                plural = "Radiology Reads"
        )})
@Slf4j
public class RadReadXnatPlugin {
}
