package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.g0;
import org.telegram.ui.Components.i0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
public final class yka implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public yka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e R;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                SessionsActivity sessionsActivity = ((zka) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        cc1.r0(sessionsActivity.getParentActivity(), 2, new xka(sessionsActivity));
                        return;
                    }
                }
                return;
            case 1:
                voa voaVar = (voa) ((xz3) obj).w;
                ArrayList arrayList = voaVar.s;
                if (!arrayList.isEmpty()) {
                    voaVar.r = TextUtils.join(" ", arrayList).toString();
                    voaVar.n = false;
                    voaVar.d();
                    voaVar.x = null;
                    if (voaVar.b != 0) {
                        voaVar.b = (byte) 0;
                        uoa uoaVar = voaVar.L;
                        if (uoaVar != null) {
                            ((ik3) uoaVar).g(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                e eVar = ((bra) obj).f.k1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).p();
                    return;
                }
                return;
            case 3:
                ((l8a) obj).run();
                return;
            case 4:
                rsa rsaVar = (rsa) obj;
                if (rsaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    psa psaVar = rsaVar.d;
                    int i = rsaVar.c[intValue];
                    dc7 dc7Var = rsaVar.b[intValue];
                    vl4 vl4Var = ((tl4) ((nk4) psaVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = vl4.w0;
                    vl4Var.e(i, rsaVar, dc7Var, intValue);
                    return;
                }
                return;
            case 5:
                ((rua) obj).i0();
                return;
            case 6:
                jva jvaVar = (jva) obj;
                if (!jvaVar.y.f && jvaVar.H.f) {
                    if (jvaVar.x.f) {
                        gva gvaVar = jvaVar.a;
                        int i2 = jvaVar.b;
                        c6 c6Var = gvaVar.n0;
                        if (c6Var != null) {
                            c6Var.b(i2);
                            return;
                        }
                        return;
                    } else if (jvaVar.c == iva.b) {
                        nm.F3(4.0f, jvaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                ((a1b) obj).dismiss();
                return;
            case 8:
                ((TableRow) obj).performClick();
                return;
            case 9:
                ((k2b) obj).run();
                return;
            case 10:
                ((k2b) obj).run();
                return;
            case 11:
                a4b a4bVar = (a4b) obj;
                new b9b(a4bVar.b, a4bVar.g).show();
                return;
            case 12:
                ((t4b) obj).dismiss();
                return;
            case 13:
                ((o7b) obj).run();
                return;
            case 14:
                if (((z8b) ((ys0) obj).d).e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R.showAsSheet(new l9b(), obj2);
                    return;
                }
                return;
            case 15:
                ((zbb) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new dv8(R2, 14, false));
                    return;
                }
                return;
            case 16:
                ((scb) obj).b.getImageReceiver().u0(false);
                return;
            case 17:
                nm.i3((l8a) obj, 100L);
                return;
            case 18:
                kdb kdbVar = (kdb) obj;
                TextView textView = kdbVar.I;
                TextView textView2 = kdbVar.H;
                uu8 uu8Var = kdbVar.J;
                if (uu8Var.getVisibility() == 0 && uu8Var.y.isEnabled()) {
                    uu8Var.performClick();
                    return;
                } else if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else {
                    return;
                }
            case 19:
                seb sebVar = (seb) obj;
                LongSparseArray longSparseArray = sebVar.n;
                yc4 yc4Var = (yc4) view.getParent();
                juc stickerSet = yc4Var.getStickerSet();
                if (stickerSet != null && sebVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (yc4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        ((v4f) sebVar.e.b).h(yc4Var.getStickerSet());
                        return;
                    }
                    sebVar.F(stickerSet, yc4Var);
                    return;
                }
                return;
            case 20:
                ((oib) obj).onBackPressed();
                return;
            case 21:
                yib yibVar = (yib) obj;
                yibVar.onClick(yibVar.b);
                return;
            case 22:
                jjb jjbVar = (jjb) ((m98) obj).h;
                if (jjbVar != null) {
                    jjbVar.run();
                    return;
                }
                return;
            case 23:
                ulb ulbVar = (ulb) obj;
                ulbVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new emb(ulbVar, (byte) 0)).start();
                return;
            case 24:
                ((vfe) obj).dismiss();
                return;
            case 25:
                y3f y3fVar = (y3f) obj;
                if (!y3fVar.b0) {
                    y3fVar.f0.run();
                }
                y3fVar.e();
                return;
            case 26:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                nm.J3(g0Var);
                return;
            case 27:
                ((pre) obj).b(true);
                return;
            case 28:
                ((pre) ((ap0) obj).c).b(true);
                return;
            default:
                eve eveVar = (eve) obj;
                ArrayList arrayList2 = eveVar.f;
                HashSet hashSet = eveVar.x;
                if (!hashSet.isEmpty()) {
                    k2d b2 = eveVar.getMessagesController().b2(Long.valueOf(eveVar.getUserConfig().e()));
                    ArrayList arrayList3 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (hashSet.contains(Long.valueOf(((bxb) arrayList2.get(i3)).id))) {
                            arrayList3.add((bxb) arrayList2.get(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        bxb bxbVar = (bxb) arrayList3.get(i4);
                        eveVar.getMessagesController().f4(bxbVar, false);
                        eveVar.getMessagesController().e0(bxbVar.id, b2);
                    }
                    eveVar.finishFragment();
                    return;
                }
                return;
        }
    }
}
