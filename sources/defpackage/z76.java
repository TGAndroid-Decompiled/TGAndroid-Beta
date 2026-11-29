package defpackage;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
public final class z76 implements Runnable {
    public final byte a;
    public final Object b;

    public z76(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        qsa qsaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                a86 a86Var = (a86) obj;
                w29 w29Var = a86Var.d;
                if (w29Var != null) {
                    a86Var.i0(w29Var.getCurrentLink());
                    return;
                }
                return;
            case 1:
                DictationAsr.k0((un3) ((wn3) obj).b, false, new Object());
                return;
            case 2:
                va6 va6Var = (va6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = va6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ua6 ua6Var = (ua6) obj2;
                    if (ua6Var.b && uptimeMillis - ua6Var.c > 5000) {
                        arrayList.remove(ua6Var);
                        va6Var.removeView(ua6Var);
                    }
                }
                z76 z76Var = va6Var.h;
                va6Var.removeCallbacks(z76Var);
                if (!arrayList.isEmpty()) {
                    va6Var.postDelayed(z76Var, 500L);
                    return;
                }
                return;
            case 3:
                ob6 ob6Var = (ob6) obj;
                ArrayList arrayList3 = ob6Var.s;
                z76 z76Var2 = ob6Var.F;
                if (z76Var2 != null) {
                    hm.r(z76Var2);
                    ob6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(ob6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    nb6 nb6Var = (nb6) arrayList3.get(size2);
                    ArrayList arrayList4 = nb6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            mb6 mb6Var = (mb6) obj3;
                            long j = mb6Var.g;
                            if (j <= 0 || currentTime - mb6Var.d > xh5.b(nb6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new k13(ob6Var, (byte) 29));
                ob6Var.n.O(true);
                ob6Var.t(true);
                ob6Var.l();
                return;
            case 4:
                xg8 xg8Var = ((zb6) obj).e.a;
                if (xg8Var != null) {
                    xg8Var.e();
                    return;
                }
                return;
            case 5:
                ((SurfaceTexture) obj).release();
                return;
            case 6:
                if (!((nd6) ((al) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    nd6.D0().Y0();
                    return;
                }
                return;
            case 7:
                try {
                    u99 currentListView = ((te6) ((re6) obj).p0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 8:
                EditTextBoldCursor[] editTextBoldCursorArr = ((ih6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    hm.E3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 9:
                mh6 mh6Var = (mh6) obj;
                t49 t49Var = mh6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = mh6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    mh6Var.E.M1(editTextBoldCursor2);
                    t49Var.getAnimatedDrawable().I(0, false, false);
                    t49Var.d();
                    return;
                }
                return;
            case 10:
                ((t49) obj).d();
                return;
            case 11:
                double currentTimeMillis = System.currentTimeMillis();
                th6 th6Var = (th6) ((by3) obj).b;
                double d = th6Var.R;
                si6 si6Var = th6Var.w;
                th6Var.R = currentTimeMillis;
                int i5 = (int) (th6Var.Q - (currentTimeMillis - d));
                th6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    si6Var.setTextSize(1, 13.0f);
                    int i9 = th6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            si6Var.setText(nd6.a0(null, null, 2131744992, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    si6Var.setText(nd6.a0(null, null, 2131752578, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                th6Var.q();
                int i10 = th6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    si6Var.setTextSize(1, 15.0f);
                    int i11 = th6Var.F;
                    if (i11 == 4) {
                        si6Var.setText(nd6.M0(2131745872, null));
                    } else if (i11 == 15) {
                        si6Var.setText(nd6.M0(2131751380, null));
                    } else if (i11 != 11 && i11 != 3) {
                        si6Var.setText(hm.E2(nd6.M0(2131745873, null), true, 0.0f, 0.0f));
                    } else {
                        si6Var.setText(nd6.M0(2131745871, null));
                    }
                    int i12 = brb.P9;
                    asb.X(si6Var, i12, null);
                    si6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 12:
                double currentTimeMillis2 = System.currentTimeMillis();
                vi6 vi6Var = ((ui6) obj).b;
                double d2 = currentTimeMillis2 - vi6Var.e0;
                vi6Var.e0 = currentTimeMillis2;
                int i13 = (int) (vi6Var.c0 - d2);
                vi6Var.c0 = i13;
                if (i13 <= 1000) {
                    vi6.n(vi6Var);
                    vi6Var.w.setVisibility(8);
                    si6 si6Var2 = vi6Var.y;
                    if (si6Var2 != null) {
                        si6Var2.setVisibility(0);
                    }
                    vi6Var.s();
                    return;
                }
                return;
            case 13:
                double currentTimeMillis3 = System.currentTimeMillis();
                vi6 vi6Var2 = ((ui6) obj).b;
                double d3 = vi6Var2.d0;
                si6 si6Var3 = vi6Var2.w;
                vi6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (vi6Var2.b0 - (currentTimeMillis3 - d3));
                vi6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = vi6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (vi6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            si6Var3.setText(nd6.a0("ResendSmsAvailableIn", null, 2131745814, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            si6Var3.setText(nd6.a0("SmsAvailableIn", null, 2131744993, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    si6Var3.setText(nd6.a0("CallAvailableIn", null, 2131752579, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                vi6Var2.t();
                int i19 = vi6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        si6Var3.setText(nd6.M0(2131745872, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        si6Var3.setText(nd6.M0(2131745870, "RequestSmsButton"));
                    } else {
                        si6Var3.setText(nd6.M0(2131745871, null));
                    }
                    int i20 = brb.P9;
                    asb.X(si6Var3, i20, null);
                    si6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 14:
                ((y75) obj).run();
                return;
            case 15:
                ((hl6) obj).q();
                return;
            case 16:
                jm6 jm6Var = (jm6) obj;
                jm6Var.k = false;
                jm6Var.c();
                return;
            case 17:
                gn6 gn6Var = (gn6) obj;
                if (gn6Var.d) {
                    gn6Var.e = true;
                    gn6Var.r = false;
                    gn6Var.f = 0.0f;
                    gn6Var.h = SystemClock.uptimeMillis();
                    gn6Var.invalidate();
                    return;
                }
                return;
            case 18:
                ((jq6) obj).d();
                return;
            case 19:
                qq6 qq6Var = (qq6) obj;
                try {
                    e14 e14Var = new e14();
                    e14Var.b = qq6Var;
                    Thread thread = new Thread(e14Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 20:
                ((t31) obj).f();
                return;
            case 21:
                fb7 fb7Var = (fb7) obj;
                if (fb7Var != null) {
                    fb7Var.a(null);
                    return;
                }
                return;
            case 22:
                op7.e().k(296, 0, (TLRPC.Document) obj, 7);
                return;
            case 23:
                ((ew6) obj).n = -1;
                return;
            case 24:
                b37 b37Var = (b37) obj;
                b37Var.f();
                b37Var.e(true);
                return;
            case 25:
                final z37 z37Var = (z37) obj;
                boolean z = z37Var.K;
                boolean z2 = !z;
                ax7 ax7Var = z37Var.e;
                y37 y37Var = z37Var.b;
                if (y37Var != null && ax7Var != null) {
                    if (z37Var.N && (qsaVar = z37Var.M) != null && qsaVar.f && !z) {
                        z37Var.Q = 0;
                        return;
                    }
                    boolean g = z37Var.g();
                    if (!z) {
                        f = (-z37Var.s) - hm.L(6.0f);
                    } else {
                        int computeVerticalScrollRange = y37Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - ax7Var.h) + z37Var.s;
                        if (computeVerticalScrollRange <= 0 && z37Var.f.K() > 0 && (i = z37Var.Q) < 3) {
                            z37Var.Q = i + 1;
                            z37Var.o(true);
                            return;
                        }
                    }
                    z37Var.Q = 0;
                    float f3 = z37Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += y37Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    qsa qsaVar2 = z37Var.M;
                    if (qsaVar2 != null) {
                        qsaVar2.d();
                    }
                    z37Var.N = z2;
                    final float translationY = y37Var.getTranslationY();
                    final float f5 = z37Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        z37Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (z37Var.P && !z) {
                            z37Var.P = false;
                            y37Var.setLayoutManager(z37Var.getNeededLayoutManager());
                            z37Var.K = true;
                            z37Var.o(true);
                        }
                    } else {
                        qsa qsaVar3 = new qsa(new bm4(translationY));
                        rsa rsaVar = new rsa(f4);
                        rsaVar.a(1.0f);
                        rsaVar.b(550.0f);
                        qsaVar3.m = rsaVar;
                        z37Var.M = qsaVar3;
                        final float f6 = f2;
                        qsaVar3.b(new zt3() {
                            @Override
                            public final void a(qsa qsaVar4, float f7, float f8) {
                                z37 z37Var2 = z37.this;
                                z37Var2.b.setTranslationY(f7);
                                z37Var2.i();
                                float f9 = translationY;
                                z37Var2.O = hm.R1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            z37Var.M.a(new b06(z37Var, z2, (byte) 2));
                        }
                        z37Var.M.a(new Object());
                        z37Var.M.h();
                    }
                    if (num != null && z37Var.getVisibility() != num.intValue()) {
                        z37Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                z37Var.Q = 0;
                return;
            case 26:
                ((n22) obj).setVisibility(8);
                return;
            case 27:
                cz7 cz7Var = (cz7) obj;
                cz7Var.z0 = true;
                cz7Var.s();
                return;
            case 28:
                ((n77) ((z57) obj).T).n.f();
                return;
            default:
                ((v77) obj).a();
                return;
        }
    }
}
