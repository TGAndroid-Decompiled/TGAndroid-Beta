package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
public final class wk4 implements Runnable {
    public final byte a;
    public final Object b;

    public wk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        w75 w75Var = (w75) this.b;
        synchronized (w75Var) {
            if (w75Var.a) {
                return;
            }
            w75Var.a = true;
            Runnable runnable = w75Var.b;
            if (runnable != null) {
                runnable.run();
                w75Var.b = null;
            }
        }
    }

    private final void b() {
        y75 y75Var = (y75) this.b;
        synchronized (y75Var) {
            if (y75Var.a) {
                return;
            }
            y75Var.a = true;
            Runnable runnable = y75Var.b;
            if (runnable != null) {
                runnable.run();
                y75Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((qj4) this.b).g;
                if (!djc.h(djc.t0).p()) {
                    ArrayList T0 = filtersSetupActivity.getMessagesController().T0();
                    int i = 0;
                    while (true) {
                        if (i < T0.size()) {
                            if (((qh7) T0.get(i)).d() && i != 0) {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList = filtersSetupActivity2.getMessagesController().I0;
                                if (i >= 0 && i < arrayList.size()) {
                                    arrayList.add(0, (qh7) arrayList.remove(i));
                                    for (int i2 = 0; i2 <= i; i2++) {
                                        ((qh7) arrayList.get(i2)).f = i2;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.h0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                m41.b0(filtersSetupActivity).J(2131624018, am.V2(jh6.a0("LimitReachedReorderFolder", null, 2131748671, jh6.M0(2131750766, null))), jh6.M0(2131746693, null), 5000, false, new nk4(filtersSetupActivity, (byte) 2)).j();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                filtersSetupActivity.g0(null);
                return;
            case 1:
                ((CancellationSignal) this.b).cancel();
                return;
            case 2:
                an4 an4Var = (an4) this.b;
                if (!an4Var.c) {
                    an4Var.setLayerType(0, null);
                    return;
                }
                return;
            case 3:
                ((wo4) this.b).invalidate();
                return;
            case 4:
                ep4 ep4Var = (ep4) ((t53) this.b).b;
                ep4Var.j.invalidate();
                ep4Var.k.requestLayout();
                return;
            case 5:
                ((bp4) this.b).invalidate();
                return;
            case 6:
                rp4 rp4Var = (rp4) ((ge) this.b).b;
                rp4Var.k();
                rp4Var.j();
                return;
            case 7:
                rp4 rp4Var2 = ((np4) this.b).b;
                rp4Var2.c.dismiss();
                rp4Var2.f.removeAllViews();
                return;
            case 8:
                ((np4) this.b).b.c.dismiss();
                return;
            case 9:
                dr4 dr4Var = (dr4) this.b;
                synchronized (dr4Var.c) {
                    if (dr4Var.h != null) {
                        try {
                            or4 d = dr4Var.d();
                            int i3 = d.e;
                            if (i3 == 2) {
                                synchronized (dr4Var.c) {
                                }
                            }
                            if (i3 == 0) {
                                int i4 = t9c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = dr4Var.a;
                                or4[] or4VarArr = {d};
                                bbf bbfVar = wfc.a;
                                qaf.a("TypefaceCompat.createFromFontInfo");
                                Typeface b = wfc.a.b(context, or4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = ebf.d(dr4Var.a, d.a);
                                if (d2 != null && b != null) {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    k7d k7dVar = new k7d(b, y2f.a(d2));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (dr4Var.c) {
                                        bte bteVar = dr4Var.h;
                                        if (bteVar != null) {
                                            bteVar.b(k7dVar);
                                        }
                                    }
                                    dr4Var.a();
                                    return;
                                }
                                throw new RuntimeException("Unable to open file.");
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                        } catch (Throwable th) {
                            synchronized (dr4Var.c) {
                                bte bteVar2 = dr4Var.h;
                                if (bteVar2 != null) {
                                    bteVar2.a(th);
                                }
                                dr4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 10:
                Iterator it = ((st4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw xz6.l(it);
            case 11:
                ((gx4) this.b).b(null);
                return;
            case 12:
                ((jx4) this.b).E();
                return;
            case 13:
                zx4 zx4Var = (zx4) this.b;
                a01 a01Var = zx4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                a01Var.a = -1L;
                a01Var.b = uptimeMillis;
                if (a.x) {
                    zx4Var.i = true;
                    return;
                } else {
                    zx4Var.d(1, 0);
                    return;
                }
            case 14:
                a73 a73Var = (a73) this.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                zx4 zx4Var2 = (zx4) a73Var.b;
                a01 a01Var2 = zx4Var2.l;
                if (!zx4Var2.m) {
                    a01Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    a01Var2.a = j;
                } else {
                    j = a01Var2.a;
                    if (j < 0) {
                        j = Math.max(300 + uptimeMillis2, a01Var2.b + 1000);
                        a01Var2.a = j;
                    }
                }
                am.r(((zx4) a73Var.b).k);
                am.g3(((zx4) a73Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 15:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 16:
                tz4 tz4Var = ((sz4) this.b).r;
                bt8 bt8Var = new bt8(tz4Var.n1, tz4Var.a, null, null, null, tz4Var.H0);
                bt8Var.A2 = true;
                bt8Var.T1 = true;
                tz4Var.n1.showDialog(bt8Var);
                return;
            case 17:
                ((dk9) this.b).a.A0();
                return;
            case 18:
                w05 w05Var = (w05) this.b;
                Drawable drawable = w05Var.Q;
                if (drawable != null && !w05Var.b0) {
                    drawable.setAlpha(255);
                }
                w05Var.a.setAlpha(1.0f);
                if (w05Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) w05Var.getParent()).removeView(w05Var);
                }
                Runnable runnable = w05Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = ((q15) this.b).n1;
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                return;
            case 20:
                rhc rhcVar = ((a35) this.b).P1;
                if (rhcVar != null) {
                    rhcVar.O(false);
                    return;
                }
                return;
            case 21:
                ((r25) this.b).d();
                return;
            case 22:
                ((x25) this.b).invalidateSelf();
                return;
            case 23:
                z25 z25Var = (z25) this.b;
                e8b e8bVar = z25Var.e;
                if (e8bVar != null) {
                    e8bVar.d();
                    z25Var.invalidateSelf();
                    return;
                }
                return;
            case 24:
                ((e55) this.b).k();
                return;
            case 25:
                a();
                return;
            case 26:
                ((g85) this.b).close();
                return;
            case 27:
                b();
                return;
            case 28:
                b95 b95Var = (b95) this.b;
                b95Var.c("AUTH_CANCELED");
                b95Var.e();
                if (exe.b == b95Var) {
                    exe.b = null;
                    return;
                }
                return;
            default:
                ((hq7) this.b).dismiss();
                return;
        }
    }
}
