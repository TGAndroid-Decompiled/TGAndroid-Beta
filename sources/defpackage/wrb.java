package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.ui.Components.UndoView;
public final class wrb implements Runnable {
    public final byte a;
    public final Object b;

    public wrb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wrb.a():void");
    }

    @Override
    public final void run() {
        boolean z;
        String str = null;
        boolean z2 = true;
        int i = 0;
        switch (this.a) {
            case 0:
                bsb bsbVar = (bsb) this.b;
                kua kuaVar = bsbVar.V;
                if (kuaVar != null && bsbVar.b0 != -1) {
                    kuaVar.a();
                    return;
                }
                return;
            case 1:
                lub lubVar = (lub) this.b;
                y37 y37Var = lubVar.b;
                int i2 = ilc.t0;
                lubVar.c = i2;
                lubVar.d = bm.d1(oj7.s1(i2).Z3, "auto_lastSelectedDialog", 0L);
                lubVar.e = false;
                lubVar.f = false;
                lubVar.g.clear();
                lubVar.h.b();
                lubVar.i.b();
                lubVar.j.b();
                lubVar.k.b();
                lubVar.l.b();
                try {
                    y37Var.p0(null);
                    ((l37) y37Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                uv7.f(((kub) this.b).g.c).k(153, 0);
                return;
            case 3:
                bm.H3(((awb) this.b).s0);
                return;
            case 4:
                vwb vwbVar = (vwb) this.b;
                vwbVar.C.invalidate();
                vwbVar.R();
                return;
            case 5:
                ((vwb) ((vw3) this.b).c).R();
                return;
            case 6:
                ((xwb) this.b).a();
                return;
            case 7:
                ixb ixbVar = (ixb) this.b;
                ixbVar.P = true;
                ixbVar.M.onFirstFrameRendered();
                return;
            case 8:
                ArrayList arrayList = ((mxb) this.b).a;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).o3(false, false);
                        ((yd2) arrayList.get(i3)).q3(false, false, false);
                    }
                }
                return;
            case 9:
                Drawable drawable = (Drawable) this.b;
                gyb.d = null;
                gyb.L();
                if (!gyb.b) {
                    gyb.i(drawable);
                    gyb.g(drawable);
                }
                uv7.e().k(282, new Object[0]);
                return;
            case 10:
                f1c f1cVar = (f1c) this.b;
                f1cVar.E = -1;
                while (true) {
                    yd2[] yd2VarArr = f1cVar.r;
                    if (i < yd2VarArr.length) {
                        yd2 yd2Var = yd2VarArr[i];
                        if (yd2Var != null) {
                            yd2Var.invalidate();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 11:
                l1c l1cVar = (l1c) this.b;
                l1cVar.K = null;
                l1cVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                return;
            case 12:
                a();
                return;
            case 13:
                r2c r2cVar = (r2c) this.b;
                u2c u2cVar = r2cVar.c;
                if (u2cVar != null) {
                    long j = u2cVar.a;
                    if (j > 0) {
                        r2cVar.e = j;
                        r2cVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ((u2c) this.b).c();
                return;
            case 15:
                x7c x7cVar = (x7c) this.b;
                ViewPropertyAnimator duration = x7cVar.animate().alpha(0.0f).setListener(new kcb(x7cVar, (byte) 13)).setDuration(300L);
                x7cVar.b = duration;
                duration.start();
                return;
            case 16:
                n8c n8cVar = (n8c) this.b;
                cnc cncVar = n8cVar.b;
                if (cncVar != null) {
                    cncVar.a(Long.valueOf(n8cVar.a.u));
                    return;
                }
                return;
            case 17:
                ((h9c) this.b).J.r.f();
                return;
            case 18:
                ((p9c) this.b).b.E0();
                return;
            case 19:
                vbc vbcVar = (vbc) ((kaa) this.b).c;
                if (vbcVar.i()) {
                    vbcVar.j();
                    return;
                }
                return;
            case 20:
                ((vcc) this.b).i();
                return;
            case 21:
                ((kec) this.b).c.setVisibility(8);
                return;
            case 22:
                ((it1) this.b).c.presentFragment(new bn9());
                return;
            case 23:
                lfc lfcVar = (lfc) this.b;
                oj7 oj7Var = lfcVar.n;
                String string = oj7Var.a4.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str2 : string.split(";")) {
                        String[] split = str2.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str3 = split2[0];
                                String str4 = split2[1];
                                if (str4.length() > 0 && str4.charAt(str4.length() - 1) == '!') {
                                    str4 = zu2.l(1, 0, str4);
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if ("null".equals(str4)) {
                                    str4 = null;
                                }
                                if (str3 != null) {
                                    lfcVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!lfcVar.w(str3)) {
                                        lfcVar.a.put(parseLong, Boolean.valueOf(!z));
                                        lfcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        lfcVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = oj7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                lfcVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((zfc) this.b).requestLayout();
                return;
            case 25:
                ((iic) this.b).f();
                return;
            case 26:
                jjc jjcVar = ((kjc) this.b).a;
                if (jjcVar != null) {
                    jjcVar.i();
                    return;
                }
                return;
            case 27:
                UndoView undoView = (UndoView) this.b;
                int i4 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 28:
                ((pkc) this.b).invalidateSelf();
                return;
            default:
                it2 it2Var = (it2) this.b;
                synchronized (((AtomicMarkableReference) it2Var.h)) {
                    if (((AtomicMarkableReference) it2Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) it2Var.h).getReference();
                        ((AtomicMarkableReference) it2Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((jm7) it2Var.a).i((String) it2Var.c, str);
                    return;
                }
                return;
        }
    }
}
