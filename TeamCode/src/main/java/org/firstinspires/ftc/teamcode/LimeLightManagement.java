package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import java.util.List;

public class LimeLightManagement {

    List<LLResultTypes.FiducialResult> fiducials;

    public void updateFiducialData(Limelight3A limelight){
        LLResult result = limelight.getLatestResult();
        fiducials = result.getFiducialResults();
    }

    
}
