package com.freevisiontech.fvmobile.widget.mosaic;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes33.dex */
public class GeometryHelper {
    public static int PointAtLineLeftRight(Point start, Point end, Point test) {
        start.f100x -= test.f100x;
        start.f101y -= test.f101y;
        end.f100x -= test.f100x;
        end.f101y -= test.f101y;
        float ret = (start.f100x * end.f101y) - (start.f101y * end.f100x);
        if (ret == 0.0f) {
            return 0;
        }
        if (ret > 0.0f) {
            return 1;
        }
        return ret < 0.0f ? -1 : 0;
    }

    public static Boolean IsTwoLineIntersect(Point start1, Point end1, Point start2, Point end2) {
        int nLine1Start = PointAtLineLeftRight(start2.m1289clone(), end2.m1289clone(), start1.m1289clone());
        int nLine1End = PointAtLineLeftRight(start2.m1289clone(), end2.m1289clone(), end1.m1289clone());
        if (nLine1Start * nLine1End > 0) {
            return false;
        }
        int nLine2Start = PointAtLineLeftRight(start1.m1289clone(), end1.m1289clone(), start2.m1289clone());
        int nLine2End = PointAtLineLeftRight(start1.m1289clone(), end1.m1289clone(), end2.m1289clone());
        if (nLine2Start * nLine2End > 0) {
            return false;
        }
        return true;
    }

    public static Boolean IsLineIntersectRect(Point start, Point end, Rect rect) {
        if (IsPointInRect(rect, start).booleanValue() || IsPointInRect(rect, end).booleanValue()) {
            return true;
        }
        if (!IsTwoLineIntersect(start, end, new Point(rect.left, rect.top), new Point(rect.left, rect.bottom)).booleanValue() && !IsTwoLineIntersect(start, end, new Point(rect.left, rect.bottom), new Point(rect.right, rect.bottom)).booleanValue() && !IsTwoLineIntersect(start, end, new Point(rect.right, rect.bottom), new Point(rect.right, rect.top)).booleanValue() && !IsTwoLineIntersect(start, end, new Point(rect.left, rect.top), new Point(rect.right, rect.top)).booleanValue()) {
            return false;
        }
        return true;
    }

    private static Boolean IsPointInRect(Rect rect, Point test) {
        return test.f100x >= ((float) rect.left) && test.f100x <= ((float) rect.right) && test.f101y >= ((float) rect.top) && test.f101y <= ((float) rect.bottom);
    }
}
