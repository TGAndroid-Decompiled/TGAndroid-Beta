package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;
public final class wo6 implements w07, l45, hb7, zc7, ny2 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static MediaRoute2Info e(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static MediaMetricsManager g(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void j(String str) {
        throw new IllegalArgumentException(str);
    }

    public static void o(String str) {
        throw new IOException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((o07) obj).a;
        if (!str.startsWith("OMX.google") && !str.startsWith("c2.android")) {
            if (Build.VERSION.SDK_INT < 26 && str.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                return -1;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void accept(Object obj) {
        px8 px8Var = (px8) obj;
        switch (this.a) {
            case 24:
                px8Var.C0();
                return;
            case 25:
                px8Var.d0();
                return;
            case 26:
            default:
                px8Var.C();
                return;
            case 27:
                px8Var.E0();
                return;
        }
    }

    @Override
    public final void f(ga7 ga7Var, int i) {
        switch (this.a) {
            case 19:
                ga7Var.getClass();
                return;
            case 20:
                ga7Var.b(i);
                return;
            default:
                ga7Var.getClass();
                return;
        }
    }

    @Override
    public final Object l(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 13:
                return new TLRPC.TL_messageEntityBold();
            case 14:
                return new TLRPC.TL_messageEntityItalic();
            case 15:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        switch (this.a) {
            case 22:
                ib7Var.getClass();
                throw new ClassCastException();
            case 23:
                ib7Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                ib7Var.getClass();
                throw new ClassCastException();
            case 26:
                return ib7Var.m(ha7Var);
        }
    }

    public wo6(byte b) {
        this.a = b;
    }
}
