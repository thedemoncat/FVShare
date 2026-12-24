package com.tuyenmonkey.mkloader.util;

import com.tuyenmonkey.mkloader.exception.InvalidNumberOfPulseException;
import com.tuyenmonkey.mkloader.type.ClassicSpinner;
import com.tuyenmonkey.mkloader.type.FishSpinner;
import com.tuyenmonkey.mkloader.type.LineSpinner;
import com.tuyenmonkey.mkloader.type.LoaderView;
import com.tuyenmonkey.mkloader.type.PhoneWave;
import com.tuyenmonkey.mkloader.type.Pulse;
import com.tuyenmonkey.mkloader.type.Radar;
import com.tuyenmonkey.mkloader.type.Sharingan;
import com.tuyenmonkey.mkloader.type.TwinFishesSpinner;
import com.tuyenmonkey.mkloader.type.Whirlpool;
import com.tuyenmonkey.mkloader.type.Worm;

/* JADX INFO: loaded from: classes.dex */
public class LoaderGenerator {
    public static LoaderView generateLoaderView(int type) {
        switch (type) {
            case 0:
                return new ClassicSpinner();
            case 1:
                return new FishSpinner();
            case 2:
                return new LineSpinner();
            case 3:
                try {
                    return new Pulse(3);
                } catch (InvalidNumberOfPulseException e) {
                    e.printStackTrace();
                    break;
                }
            case 4:
                try {
                    return new Pulse(4);
                } catch (InvalidNumberOfPulseException e2) {
                    e2.printStackTrace();
                    break;
                }
            case 5:
                try {
                    return new Pulse(5);
                } catch (InvalidNumberOfPulseException e3) {
                    e3.printStackTrace();
                    break;
                }
            case 6:
                return new Radar();
            case 7:
                return new TwinFishesSpinner();
            case 8:
                return new Worm();
            case 9:
                return new Whirlpool();
            case 10:
                return new PhoneWave();
            case 11:
                return new Sharingan();
            default:
                return new ClassicSpinner();
        }
    }

    public static LoaderView generateLoaderView(String type) {
        switch (type) {
            case "ClassicSpinner":
                return new ClassicSpinner();
            case "FishSpinner":
                return new FishSpinner();
            case "LineSpinner":
                return new LineSpinner();
            case "ThreePulse":
                try {
                    return new Pulse(3);
                } catch (InvalidNumberOfPulseException e) {
                    e.printStackTrace();
                    break;
                }
            case "FourPulse":
                try {
                    return new Pulse(4);
                } catch (InvalidNumberOfPulseException e2) {
                    e2.printStackTrace();
                    break;
                }
            case "FivePulse":
                try {
                    return new Pulse(5);
                } catch (InvalidNumberOfPulseException e3) {
                    e3.printStackTrace();
                    break;
                }
            case "Radar":
                return new Radar();
            case "TwinFishesSpinner":
                return new TwinFishesSpinner();
            case "Worm":
                return new Worm();
            case "Whirlpool":
                return new Whirlpool();
            case "PhoneWave":
                return new PhoneWave();
            case "Sharingan":
                return new Sharingan();
            default:
                return new ClassicSpinner();
        }
    }
}
