package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class zf6 implements gr6, fy4, f27, x37, kv2, v37 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint e(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static MediaRoute2Info f(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static void g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static void h(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void i(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((yq6) obj).a;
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
        bn8 bn8Var = (bn8) obj;
        switch (this.a) {
            case 19:
                bn8Var.C0();
                return;
            case 20:
                bn8Var.d0();
                return;
            case 21:
            default:
                bn8Var.I();
                return;
            case 22:
                bn8Var.E0();
                return;
            case 23:
                bn8Var.C();
                return;
        }
    }

    @Override
    public final void b(e17 e17Var, int i) {
        switch (this.a) {
            case 14:
                e17Var.getClass();
                return;
            case 15:
                e17Var.b(i);
                return;
            default:
                e17Var.getClass();
                return;
        }
    }

    @Override
    public final void c(bn8 bn8Var, f17 f17Var, List list) {
        switch (this.a) {
            case 27:
                bn8Var.w0(list);
                return;
            default:
                bn8Var.w0(list);
                return;
        }
    }

    @Override
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        switch (this.a) {
            case 17:
                g27Var.getClass();
                throw new ClassCastException();
            case 18:
                g27Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                g27Var.getClass();
                throw new ClassCastException();
            case 21:
                return g27Var.m(f17Var);
            case 24:
                g27Var.getClass();
                throw new ClassCastException();
            case 25:
                yrf yrfVar = g27Var.e;
                g27Var.q(f17Var);
                yrfVar.getClass();
                return tve.c(new aha(-6));
        }
    }

    @Override
    public final Object m(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 8:
                return new TLRPC.TL_messageEntityBold();
            case 9:
                return new TLRPC.TL_messageEntityItalic();
            case 10:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    public zf6(byte b) {
        this.a = b;
    }
}
