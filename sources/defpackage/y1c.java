package defpackage;

import android.net.Uri;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.webrtc.VideoFileRenderer;
public final class y1c implements Runnable {
    public final byte a;
    public final Object b;

    public y1c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        zi4 zi4Var = (zi4) this.b;
        Map map = null;
        ((AtomicReference) zi4Var.c).set(null);
        synchronized (zi4Var) {
            if (((AtomicMarkableReference) zi4Var.b).isMarked()) {
                map = ((zz5) ((AtomicMarkableReference) zi4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) zi4Var.b;
                atomicMarkableReference.set((zz5) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            hr2 hr2Var = (hr2) zi4Var.d;
            ((bi7) hr2Var.a).h((String) hr2Var.c, map, zi4Var.a);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                z1c z1cVar = (z1c) this.b;
                ngc ngcVar = z1cVar.b;
                if (ngcVar != null) {
                    ngcVar.a(Long.valueOf(z1cVar.a.t));
                    return;
                }
                return;
            case 1:
                ((t2c) this.b).J.r.f();
                return;
            case 2:
                ((b3c) this.b).b.C0();
                return;
            case 3:
                j5c j5cVar = (j5c) ((a5a) this.b).c;
                if (j5cVar.i()) {
                    j5cVar.j();
                    return;
                }
                return;
            case 4:
                ((j6c) this.b).i();
                return;
            case 5:
                ((y7c) this.b).c.setVisibility(8);
                return;
            case 6:
                ((cs1) this.b).c.presentFragment(new vh9());
                return;
            case 7:
                y8c y8cVar = (y8c) this.b;
                ef7 ef7Var = y8cVar.n;
                String string = ef7Var.Y3.getString("translating_dialog_languages2", null);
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
                                    str4 = ls2.m(1, 0, str4);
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
                                    y8cVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!y8cVar.v(str3)) {
                                        y8cVar.a.put(parseLong, Boolean.valueOf(!z));
                                        y8cVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        y8cVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = ef7Var.Y3.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str5 : stringSet) {
                            try {
                                y8cVar.h.add(Long.valueOf(Long.parseLong(str5)));
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((l9c) this.b).requestLayout();
                return;
            case 9:
                ((ybc) this.b).f();
                return;
            case 10:
                ycc yccVar = ((zcc) this.b).a;
                if (yccVar != null) {
                    yccVar.g();
                    return;
                }
                return;
            case 11:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 12:
                ((dec) this.b).invalidateSelf();
                return;
            case 13:
                hr2 hr2Var = (hr2) this.b;
                synchronized (((AtomicMarkableReference) hr2Var.h)) {
                    if (((AtomicMarkableReference) hr2Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) hr2Var.h).getReference();
                        ((AtomicMarkableReference) hr2Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((bi7) hr2Var.a).i((String) hr2Var.c, str);
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                ug4 ug4Var = ((jic) this.b).b;
                if (ug4Var != null) {
                    ug4Var.b(false, true, false);
                    return;
                }
                return;
            case 16:
                VideoFileRenderer.b((VideoFileRenderer) this.b);
                return;
            case 17:
                ((xic) this.b).c();
                return;
            case 18:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 19:
                jjc jjcVar = (jjc) this.b;
                d74 d74Var = jjcVar.d;
                if (d74Var != null) {
                    TextureView textureView = jjcVar.n;
                    d74Var.y1();
                    if (textureView != null && textureView == d74Var.X) {
                        d74Var.y1();
                        d74Var.i1();
                        d74Var.q1(null);
                        d74Var.f1(0, 0);
                    }
                    jjcVar.d.s1(jjcVar.n);
                    ArrayList arrayList = jjcVar.O;
                    if (arrayList != null) {
                        jjcVar.j0(arrayList, jjcVar.P);
                    } else {
                        boolean z3 = jjcVar.V;
                        Uri uri = jjcVar.R;
                        String str6 = jjcVar.T;
                        if (z3) {
                            jjcVar.k0(uri, str6, jjcVar.S, jjcVar.U);
                        } else {
                            jjcVar.i0(uri, str6);
                        }
                    }
                    jjcVar.g0();
                    return;
                }
                return;
            case 20:
                jjc jjcVar2 = (jjc) ((bq9) this.b).f;
                jjcVar2.b0.removeCallbacksAndMessages(null);
                jjcVar2.L.y(false, null);
                return;
            case 21:
                ((rjc) this.b).g = false;
                return;
            case 22:
                ((xjc) this.b).a();
                return;
            case 23:
                bkc bkcVar = (bkc) this.b;
                bkcVar.h = 0.0f;
                lm lmVar = bkcVar.b;
                if (lmVar != null) {
                    lmVar.u();
                    bkcVar.b = null;
                    return;
                }
                return;
            case 24:
                ((gnc) this.b).c();
                return;
            case 25:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 26:
                ((eoc) this.b).a.y();
                return;
            case 27:
                ((foc) this.b).a.y();
                return;
            case 28:
                noc nocVar = ((doc) this.b).b;
                nocVar.L0.e();
                fpc.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                nocVar.Z.setCornerRadius(-1.0f);
                nocVar.d0.d.e();
                nocVar.e0.d.e();
                nocVar.c0.e();
                nocVar.b();
                nocVar.u0.d();
                fpc.T = false;
                nocVar.E0 = false;
                noc.m1 = null;
                gpc.c();
                return;
            default:
                loc locVar = (loc) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (locVar.a.n0 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().requestVideoCall(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
