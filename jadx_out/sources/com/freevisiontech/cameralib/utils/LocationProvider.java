package com.freevisiontech.cameralib.utils;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;

/* JADX INFO: loaded from: classes33.dex */
public class LocationProvider {
    private static final String TAG = "HHBLocationProvider";
    private final Context context;
    private MyLocationListener[] locationListeners;
    private final LocationManager locationManager;
    private volatile boolean test_force_no_location;

    public LocationProvider(Context context) {
        this.context = context;
        this.locationManager = (LocationManager) context.getSystemService("location");
    }

    public Location getLocation() {
        if (this.locationListeners != null && !this.test_force_no_location) {
            for (MyLocationListener locationListener : this.locationListeners) {
                Location location = locationListener.getLocation();
                if (location != null) {
                    return location;
                }
            }
            return null;
        }
        return null;
    }

    private static class MyLocationListener implements LocationListener {
        private Location location;
        volatile boolean test_has_received_location;

        private MyLocationListener() {
        }

        /* synthetic */ MyLocationListener(C05211 x0) {
            this();
        }

        Location getLocation() {
            return this.location;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            CameraUtils.LogV("HHBLocationProvider", "onLocationChanged");
            this.test_has_received_location = true;
            if (location != null) {
                if (location.getLatitude() != 0.0d || location.getLongitude() != 0.0d) {
                    this.location = location;
                }
            }
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String provider, int status, Bundle extras) {
            switch (status) {
                case 0:
                case 1:
                    if (status == 0) {
                        CameraUtils.LogV("HHBLocationProvider", "location provider out of service");
                    } else if (status == 1) {
                        CameraUtils.LogV("HHBLocationProvider", "location provider temporarily unavailable");
                    }
                    this.location = null;
                    this.test_has_received_location = false;
                    break;
            }
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String provider) {
            CameraUtils.LogV("HHBLocationProvider", "onProviderDisabled");
            this.location = null;
            this.test_has_received_location = false;
        }
    }

    public boolean setupLocationListener() {
        if (this.locationListeners == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                boolean has_coarse_location_permission = ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
                boolean has_fine_location_permission = ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_FINE_LOCATION") == 0;
                if (!has_coarse_location_permission || !has_fine_location_permission) {
                    CameraUtils.LogV("HHBLocationProvider", "location permission not available");
                    return false;
                }
            }
            this.locationListeners = new MyLocationListener[2];
            this.locationListeners[0] = new MyLocationListener(null);
            this.locationListeners[1] = new MyLocationListener(null);
            if (this.locationManager.getAllProviders().contains("network")) {
                this.locationManager.requestLocationUpdates("network", 1000L, 0.0f, this.locationListeners[1]);
            } else {
                CameraUtils.LogV("HHBLocationProvider", "don't have a NETWORK_PROVIDER");
            }
            if (this.locationManager.getAllProviders().contains("gps")) {
                this.locationManager.requestLocationUpdates("gps", 1000L, 0.0f, this.locationListeners[0]);
                CameraUtils.LogV("HHBLocationProvider", "created fine (gps) location listener");
            } else {
                CameraUtils.LogV("HHBLocationProvider", "don't have a GPS_PROVIDER");
            }
        }
        return true;
    }

    public void freeLocationListeners() {
        CameraUtils.LogV("HHBLocationProvider", "freeLocationListeners");
        if (this.locationListeners != null) {
            if (Build.VERSION.SDK_INT >= 23) {
                boolean has_coarse_location_permission = ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
                boolean has_fine_location_permission = ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_FINE_LOCATION") == 0;
                if (!has_coarse_location_permission && !has_fine_location_permission) {
                    CameraUtils.LogV("HHBLocationProvider", "location permission not available");
                    return;
                }
            }
            for (int i = 0; i < this.locationListeners.length; i++) {
                this.locationManager.removeUpdates(this.locationListeners[i]);
                this.locationListeners[i] = null;
            }
            this.locationListeners = null;
        }
    }

    public void setForceNoLocation(boolean test_force_no_location) {
        this.test_force_no_location = test_force_no_location;
    }

    public boolean hasLocationListeners() {
        if (this.locationListeners == null || this.locationListeners.length != 2) {
            return false;
        }
        for (MyLocationListener locationListener : this.locationListeners) {
            if (locationListener == null) {
                return false;
            }
        }
        return true;
    }

    public static String locationToDMS(double coord) {
        String sign = coord < 0.0d ? "-" : "";
        double coord2 = Math.abs(coord);
        int intPart = (int) coord2;
        boolean is_zero = intPart == 0;
        String degrees = String.valueOf(intPart);
        double mod = coord2 - ((double) intPart);
        double coord3 = mod * 60.0d;
        int intPart2 = (int) coord3;
        boolean is_zero2 = is_zero && intPart2 == 0;
        double mod2 = coord3 - ((double) intPart2);
        String minutes = String.valueOf(intPart2);
        int intPart3 = (int) (mod2 * 60.0d);
        boolean is_zero3 = is_zero2 && intPart3 == 0;
        String seconds = String.valueOf(intPart3);
        if (is_zero3) {
            sign = "";
        }
        return sign + degrees + "°" + minutes + "'" + seconds + "\"";
    }
}
