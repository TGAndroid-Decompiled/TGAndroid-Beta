package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zq1 implements gb9, jj8, zc8 {
    public final wu1 a;

    public zq1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override
    public final TextureView V() {
        return this.a.U8;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        hc2 hc2Var;
        z77 messageObject;
        z77 messageObject2;
        int i2;
        wue wueVar;
        wu1 wu1Var = this.a;
        z = ((e) wu1Var).inPreviewMode;
        if (!z) {
            wu1Var.W4 = true;
            boolean z2 = view instanceof wl1;
            if (z2 && (messageObject2 = ((wl1) view).getMessageObject()) != null) {
                gac gacVar = messageObject2.k.action;
                if (gacVar instanceof cec) {
                    cec cecVar = (cec) gacVar;
                    if (cecVar.expires > wu1Var.getConnectionsManager().getCurrentTime() && !messageObject2.b4() && z77.E0(messageObject2.k) == 777000) {
                        Activity parentActivity = wu1Var.getParentActivity();
                        i2 = ((e) wu1Var).currentAccount;
                        long j = cecVar.session_id;
                        int j1 = messageObject2.j1();
                        wueVar = ((e) wu1Var).resourceProvider;
                        aa5.q(parentActivity, i2, j, j1, wueVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                wl1 wl1Var = (wl1) view;
                if (wl1Var.getMessageObject().l0) {
                    if (!wu1Var.yb) {
                        Bundle bundle = new Bundle();
                        int i3 = wl1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", wu1Var.q6);
                        bundle.putLong("topic_id", wu1Var.b());
                        bundle.putInt("type", 0);
                        q91 q91Var = new q91(0, i3, bundle);
                        q91Var.R = wu1Var;
                        wu1Var.presentFragment(q91Var);
                        return;
                    }
                    return;
                } else if (wl1Var.getMessageObject() != null && (wl1Var.getMessageObject().k.action instanceof iac)) {
                    wu1Var.getNotificationCenter().k(ws7.t3, Long.valueOf(wu1Var.q6));
                    return;
                }
            }
            if (z2) {
                wl1 wl1Var2 = (wl1) view;
                if (wl1Var2.getMessageObject() != null && (wl1Var2.getMessageObject().k.action instanceof gdc)) {
                    pm.i3(new ze(this, wl1Var2.getMessageObject().S1(), (byte) 17), 16L);
                    return;
                }
            }
            aVar = ((e) wu1Var).actionBar;
            if (!aVar.D() && !wu1Var.m8()) {
                if ((view instanceof hc2) && (messageObject = (hc2Var = (hc2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.o6();
                    messageObject.M1 = true;
                    hc2Var.P1();
                    view.requestLayout();
                    if (i >= 0) {
                        wu1Var.H0.g(i);
                        return;
                    }
                    return;
                }
                wu1Var.f6(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof hc2) {
                tt1 tt1Var = wu1Var.D9;
                hc2 hc2Var2 = (hc2) view;
                if (tt1Var.y(hc2Var2.getMessageObject())) {
                    return;
                }
                z3 = !hc2Var2.Q2(f);
            }
            wu1Var.cb(view, f, f2, z3);
        }
    }

    @Override
    public final void h0(z77 z77Var) {
        wu1 wu1Var;
        Bitmap bitmap;
        if (z77Var == null) {
            return;
        }
        if (MediaController.x().H(z77Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.E0.getChildCount();
                wu1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (wu1Var.E0.getChildAt(i) instanceof hc2) {
                    hc2 hc2Var = (hc2) this.a.E0.getChildAt(i);
                    if (hc2Var.getMessageObject() != null && hc2Var.getMessageObject().j1() == z77Var.j1()) {
                        tn l = hc2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                es1 es1Var = this.a.fb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                lj8 lj8Var = es1Var.d;
                                if (lj8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = lj8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                qe4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            wu1Var.l6(true);
            MediaController x = MediaController.x();
            wu1 wu1Var2 = this.a;
            x.o0(wu1Var2.U8, wu1Var2.S8, wu1Var2.Q8, true);
        }
        this.a.E0.invalidate();
    }

    @Override
    public final void o(View view, float f, float f2) {
        z77 messageObject;
        lqb lqbVar;
        lqb lqbVar2;
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() != null && !wu1Var.B() && !wu1Var.f8() && !wu1Var.isInPreviewMode() && !wu1Var.l8()) {
            if (view instanceof hc2) {
                messageObject = ((hc2) view).getPrimaryMessageObject();
            } else if (view instanceof wl1) {
                messageObject = ((wl1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            z77 z77Var = messageObject;
            if (!(z77Var.k instanceof TLRPC.TL_message_secret) && z77Var.z() && !z77Var.u3() && z77Var.D != 27) {
                iqb iqbVar = wu1Var.e;
                if (iqbVar == null || gd2.V(iqbVar) || gd2.w(26, wu1Var.e)) {
                    boolean z = false;
                    l99.b(false);
                    String T = wu1Var.getMediaDataController().T();
                    if (T.startsWith("animated_")) {
                        if (wu1Var.q6 >= 0) {
                            z = true;
                        }
                        if (!z && (lqbVar2 = wu1Var.y8) != null) {
                            z = gd2.w0(lqbVar2, T);
                        }
                        if (z) {
                            wu1Var.Hb(view, z77Var, null, null, f, f2, p99.c(T), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    blb blbVar = (blb) wu1Var.getMediaDataController().r.get(T);
                    if (blbVar != null && !z77Var.E4()) {
                        if (wu1Var.q6 >= 0) {
                            z = true;
                        }
                        if (!z && (lqbVar = wu1Var.y8) != null) {
                            z = gd2.w0(lqbVar, blbVar.reaction);
                        }
                        if (z) {
                            wu1Var.Hb(view, z77Var, null, null, f, f2, p99.b(blbVar), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void p(z77 z77Var) {
        wu1 wu1Var = this.a;
        wu1Var.E0.P0(true);
        wu1Var.E0.I0();
        if (MediaController.x().H(z77Var)) {
            wu1Var.q1.removeView(wu1Var.Q8);
            wu1Var.Q8 = null;
            wu1Var.U8 = null;
            wu1Var.S8 = null;
        }
        for (int i = 0; i < wu1Var.E0.getChildCount(); i++) {
            if (wu1Var.E0.getChildAt(i) instanceof hc2) {
                hc2 hc2Var = (hc2) wu1Var.E0.getChildAt(i);
                if (hc2Var.getMessageObject() != null && hc2Var.getMessageObject().j1() == z77Var.j1()) {
                    hc2Var.getPhotoImage().t0(false, true);
                }
            }
        }
    }

    @Override
    public final boolean u(View view) {
        boolean z;
        z77 b;
        a aVar;
        lqb lqbVar;
        wu1 wu1Var = this.a;
        if (!wu1Var.l8() && (!(view instanceof hc2) || !((hc2) view).f3())) {
            String T = wu1Var.getMediaDataController().T();
            blb blbVar = (blb) wu1Var.getMediaDataController().r.get(T);
            if (blbVar != null || (T != null && T.startsWith("animated_"))) {
                if (wu1Var.q6 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (lqbVar = wu1Var.y8) != null) {
                    if (blbVar != null) {
                        T = blbVar.reaction;
                    }
                    z = gd2.w0(lqbVar, T);
                }
                if (z && (b = mmh.b(view)) != null && !b.l0 && !b.B4() && b.z() && !b.m3()) {
                    aVar = ((e) wu1Var).actionBar;
                    if (!aVar.D() && !wu1Var.B() && !wu1Var.f8() && !b.E4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void z1() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            this.a.startActivityForResult(createChooser, 1);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList) {
    }
}
