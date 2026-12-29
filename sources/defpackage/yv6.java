package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.tgnet.TLRPC;
public final class yv6 implements Runnable {
    public final byte a;
    public final Object b;

    public yv6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        sza szaVar;
        int i2;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        int i3 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zv6) obj).e();
                return;
            case 1:
                tm4 tm4Var = (tm4) obj;
                if (!tm4Var.b) {
                    tm4Var.b = true;
                    tm4Var.c = null;
                    tm4Var.e = null;
                    nb5 nb5Var = (nb5) tm4Var.d;
                    tm4Var.d = null;
                    if (nb5Var != null) {
                        nb5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                gw6 gw6Var = (gw6) obj;
                try {
                    hw6 hw6Var = new hw6();
                    hw6Var.b = gw6Var;
                    Thread thread = new Thread(hw6Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 3:
                ((m41) obj).f();
                return;
            case 4:
                dg7 dg7Var = (dg7) obj;
                if (dg7Var != null) {
                    dg7Var.a(null);
                    return;
                }
                return;
            case 5:
                ex7.e().k(302, 0, (TLRPC.Document) obj, 7);
                return;
            case 6:
                ((u17) obj).n = -1;
                return;
            case 7:
                p87 p87Var = (p87) obj;
                p87Var.f();
                p87Var.e(true);
                return;
            case 8:
                final l97 l97Var = (l97) obj;
                boolean z = l97Var.N;
                boolean z2 = !z;
                h58 h58Var = l97Var.e;
                k97 k97Var = l97Var.b;
                if (k97Var != null && h58Var != null) {
                    if (l97Var.Q && (szaVar = l97Var.P) != null && szaVar.f && !z) {
                        l97Var.T = 0;
                        return;
                    }
                    boolean g = l97Var.g();
                    if (!z) {
                        f = (-l97Var.s) - nm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = k97Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - h58Var.h) + l97Var.s;
                        if (computeVerticalScrollRange <= 0 && l97Var.f.K() > 0 && (i = l97Var.T) < 3) {
                            l97Var.T = i + 1;
                            l97Var.o(true);
                            return;
                        }
                    }
                    l97Var.T = 0;
                    float f2 = l97Var.w;
                    final float f3 = 0.0f;
                    if (g) {
                        max = -Math.max(0.0f, f2 - f);
                    } else {
                        max = Math.max(0.0f, f2 - f) + (-f2);
                    }
                    if (!z && !g) {
                        max += k97Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    sza szaVar2 = l97Var.P;
                    if (szaVar2 != null) {
                        szaVar2.d();
                    }
                    l97Var.Q = z2;
                    final float translationY = k97Var.getTranslationY();
                    final float f5 = l97Var.R;
                    if (!z) {
                        f3 = 1.0f;
                    }
                    if (translationY == f4) {
                        l97Var.P = null;
                        if (z) {
                            i3 = 0;
                        }
                        num = Integer.valueOf(i3);
                        if (l97Var.S && !z) {
                            l97Var.S = false;
                            k97Var.setLayoutManager(l97Var.getNeededLayoutManager());
                            l97Var.N = true;
                            l97Var.o(true);
                        }
                    } else {
                        sza szaVar3 = new sza(new pp4(translationY));
                        tza tzaVar = new tza(f4);
                        tzaVar.a(1.0f);
                        tzaVar.b(550.0f);
                        szaVar3.m = tzaVar;
                        l97Var.P = szaVar3;
                        szaVar3.b(new gw3() {
                            @Override
                            public final void a(sza szaVar4, float f6, float f7) {
                                l97 l97Var2 = l97.this;
                                l97Var2.b.setTranslationY(f6);
                                l97Var2.i();
                                float f8 = translationY;
                                l97Var2.R = nm.V1(f5, f3, (f6 - f8) / (f4 - f8));
                            }
                        });
                        if (!z) {
                            l97Var.P.a(new c56(l97Var, z2, (byte) 2));
                        }
                        l97Var.P.a(new Object());
                        l97Var.P.h();
                    }
                    if (num != null && l97Var.getVisibility() != num.intValue()) {
                        l97Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                l97Var.T = 0;
                return;
            case 9:
                ((fb7) obj).setVisibility(8);
                return;
            case 10:
                i78 i78Var = (i78) obj;
                i78Var.C0 = true;
                i78Var.s();
                return;
            case 11:
                ((wc7) ((kb7) obj).T).n.f();
                return;
            case 12:
                ((ed7) obj).a();
                return;
            case 13:
                nm.J3(((me7) obj).o1);
                return;
            case 14:
                ((so1) obj).run();
                return;
            case 15:
                kfb kfbVar = ((qk7) obj).H;
                if (kfbVar != null) {
                    kfbVar.p(3, true);
                    return;
                }
                return;
            case 16:
                ((ng2) obj).a(null);
                return;
            case 17:
                ((dp7) obj).invalidateSelf();
                return;
            case 18:
                try {
                    ((cr7) obj).c.s(agg.p());
                    return;
                } catch (Exception e2) {
                    tgg.e("MultiInputVG", "Error releasing GlObjectsProvider", e2);
                    return;
                }
            case 19:
                cr7 cr7Var = (cr7) ((nk4) obj).a;
                cr7Var.d.a(cr7Var.s);
                return;
            case 20:
                okb okbVar = (okb) obj;
                if (okbVar.M) {
                    okbVar.M = false;
                    okbVar.invalidate();
                    return;
                }
                return;
            case 21:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 22:
                ((qr7) obj).invalidateSelf();
                return;
            case 23:
                jt7 jt7Var = (jt7) obj;
                tc3 tc3Var = (tc3) jt7Var.a.get();
                if (tc3Var != null) {
                    int h = jt7Var.c.h();
                    uc3 uc3Var = tc3Var.a;
                    synchronized (uc3Var) {
                        int i4 = uc3Var.n;
                        if (i4 == 0 || uc3Var.e) {
                            if (i4 != h || uc3Var.o == null) {
                                uc3Var.n = h;
                                if (h != 1 && h != 0 && h != 8) {
                                    if (uc3Var.o == null) {
                                        Context context = uc3Var.a;
                                        String str = lbf.a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                d = aug.d(networkCountryIso);
                                                uc3Var.o = d;
                                            }
                                        }
                                        d = aug.d(Locale.getDefault().getCountry());
                                        uc3Var.o = d;
                                    }
                                    uc3Var.l = uc3Var.c(h);
                                    uc3Var.d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    if (uc3Var.g > 0) {
                                        i2 = (int) (elapsedRealtime - uc3Var.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    uc3Var.e(uc3Var.i, i2, uc3Var.l);
                                    uc3Var.h = elapsedRealtime;
                                    uc3Var.i = 0L;
                                    uc3Var.k = 0L;
                                    uc3Var.j = 0L;
                                    exa exaVar = uc3Var.f;
                                    exaVar.a.clear();
                                    exaVar.c = -1;
                                    exaVar.d = 0;
                                    exaVar.e = 0;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 24:
                nm.J3(((qt7) ((nk4) obj).a).I1);
                return;
            case 25:
                ((vu7) obj).requestLayout();
                return;
            case 26:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 27:
                ((tu7) obj).l.setVisibility(4);
                return;
            case 28:
                ((nm3) obj).jumpDrawablesToCurrentState();
                return;
            default:
                dv7 dv7Var = (dv7) obj;
                dv7Var.y = null;
                dv7Var.n0(true);
                return;
        }
    }
}
