package org.nrg.xnat.turbine.modules.screens;

import lombok.extern.slf4j.Slf4j;
import org.apache.turbine.util.RunData;
import org.apache.velocity.context.Context;
import org.nrg.xdat.turbine.modules.screens.SecureReport;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

@Slf4j
public class UploadKeyImages extends SecureReport {
    private static final SimpleDateFormat FORMATTER = new SimpleDateFormat ("yyyyMMdd_hhmmss");
    @Override
    public void finalProcessing(RunData data, Context context) {
        final Date date = Calendar.getInstance().getTime();
        log.debug("Inserting date {} as uploadID", date);
        context.put("uploadID", FORMATTER.format(date));
    }
}
