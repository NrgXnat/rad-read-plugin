package org.nrg.xnat.turbine.modules.screens;

import lombok.extern.slf4j.Slf4j;
import org.apache.turbine.util.RunData;
import org.apache.velocity.context.Context;
import org.nrg.xdat.turbine.modules.screens.SecureReport;
import org.nrg.xdat.om.RadRadiologyreaddata;
import org.nrg.xdat.om.XnatImagesessiondata;

/**
 * @author XDAT
 *
 */
@Slf4j
public class XDATScreen_report_rad_radiologyReadData extends SecureReport {
	/* (non-Javadoc)
	 * @see org.nrg.xdat.turbine.modules.screens.SecureReport#finalProcessing(org.apache.turbine.util.RunData, org.apache.velocity.context.Context)
	 */
	public void finalProcessing(RunData data, Context context) {
		try{
			final RadRadiologyreaddata om = new RadRadiologyreaddata(item);
			final XnatImagesessiondata mr = om.getImageSessionData();
			context.put("om", om);
			context.put("mr",mr);
			context.put("subject",mr.getSubjectData());
		} catch(Exception ignored){}
	}
}
