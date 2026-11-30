package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class wd6 implements cp6, fw4, c07, u17, xt2, s17 {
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
        String str = ((uo6) obj).a;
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
        yj8 yj8Var = (yj8) obj;
        switch (this.a) {
            case 19:
                yj8Var.C0();
                return;
            case 20:
                yj8Var.d0();
                return;
            case 21:
            default:
                yj8Var.I();
                return;
            case 22:
                yj8Var.E0();
                return;
            case 23:
                yj8Var.C();
                return;
        }
    }

    @Override
    public final void b(bz6 bz6Var, int i) {
        switch (this.a) {
            case 14:
                bz6Var.getClass();
                return;
            case 15:
                bz6Var.b(i);
                return;
            default:
                bz6Var.getClass();
                return;
        }
    }

    @Override
    public final void c(yj8 yj8Var, cz6 cz6Var, List list) {
        switch (this.a) {
            case 27:
                yj8Var.w0(list);
                return;
            default:
                yj8Var.w0(list);
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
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

    @Override
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        switch (this.a) {
            case 17:
                d07Var.getClass();
                throw new ClassCastException();
            case 18:
                d07Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                d07Var.getClass();
                throw new ClassCastException();
            case 21:
                return d07Var.m(cz6Var);
            case 24:
                d07Var.getClass();
                throw new ClassCastException();
            case 25:
                hof hofVar = d07Var.e;
                d07Var.q(cz6Var);
                hofVar.getClass();
                return zre.c(new zda(-6));
        }
    }

    public wd6(byte b) {
        this.a = b;
    }
}
