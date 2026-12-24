package defpackage;

import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.f0;
import org.telegram.ui.Components.h0;
import org.telegram.ui.LaunchActivity;
public final class wsa implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public wsa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e R;
        bic bicVar;
        long a;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                e eVar = ((xsa) obj).f.h1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).o();
                    return;
                }
                return;
            case 1:
                ((jha) obj).run();
                return;
            case 2:
                oua ouaVar = (oua) obj;
                if (ouaVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    mua muaVar = ouaVar.d;
                    int i2 = ouaVar.c[intValue];
                    fc7 fc7Var = ouaVar.b[intValue];
                    vk4 vk4Var = ((tk4) ((d65) muaVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = vk4.t0;
                    vk4Var.e(i2, ouaVar, fc7Var, intValue);
                    return;
                }
                return;
            case 3:
                ((mwa) obj).a0();
                return;
            case 4:
                gxa gxaVar = (gxa) obj;
                if (!gxaVar.y.f && gxaVar.E.f) {
                    if (gxaVar.x.f) {
                        dxa dxaVar = gxaVar.a;
                        int i3 = gxaVar.b;
                        d6 d6Var = dxaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            return;
                        }
                        return;
                    } else if (gxaVar.c == fxa.b) {
                        bm.E3(4.0f, gxaVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ((u2b) obj).dismiss();
                return;
            case 6:
                ((TableRow) obj).performClick();
                return;
            case 7:
                ((d4b) obj).run();
                return;
            case 8:
                ((d4b) obj).run();
                return;
            case 9:
                t5b t5bVar = (t5b) obj;
                new vab(t5bVar.b, t5bVar.g).show();
                return;
            case 10:
                ((m6b) obj).dismiss();
                return;
            case 11:
                ((h9b) obj).run();
                return;
            case 12:
                if (((tab) ((is0) obj).d).e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R.showAsSheet(new fbb(), obj2);
                    return;
                }
                return;
            case 13:
                ((ydb) obj).dismiss();
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.showDialog(new lv8(R2, 14, false));
                    return;
                }
                return;
            case 14:
                ((teb) obj).b.getImageReceiver().u0(false);
                return;
            case 15:
                bm.h3((gx9) obj, 100L);
                return;
            case 16:
                lfb lfbVar = (lfb) obj;
                TextView textView = lfbVar.F;
                TextView textView2 = lfbVar.E;
                cv8 cv8Var = lfbVar.G;
                if (cv8Var.getVisibility() == 0 && cv8Var.y.isEnabled()) {
                    cv8Var.performClick();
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
            case 17:
                ugb ugbVar = (ugb) obj;
                LongSparseArray longSparseArray = ugbVar.n;
                cc4 cc4Var = (cc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = cc4Var.getStickerSet();
                if (stickerSet != null && ugbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (cc4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        ugbVar.e.a.h(cc4Var.getStickerSet());
                        return;
                    }
                    ugbVar.F(stickerSet, cc4Var);
                    return;
                }
                return;
            case 18:
                ((pkb) obj).onBackPressed();
                return;
            case 19:
                ykb ykbVar = (ykb) obj;
                ykbVar.onClick(ykbVar.b);
                return;
            case 20:
                mlb mlbVar = (mlb) ((i98) obj).h;
                if (mlbVar != null) {
                    mlbVar.run();
                    return;
                }
                return;
            case 21:
                znb znbVar = (znb) obj;
                znbVar.b.u1.animate().alpha(0.0f).setDuration(150L).setListener(new job(znbVar, (byte) 0)).start();
                return;
            case 22:
                ((gub) obj).dismiss();
                return;
            case 23:
                f0 f0Var = ((h0) obj).b;
                f0Var.setText("");
                bm.I3(f0Var);
                return;
            case 24:
                ((m6c) obj).b(true);
                return;
            case 25:
                ((m6c) ((io0) obj).c).b(true);
                return;
            case 26:
                cac cacVar = (cac) obj;
                ArrayList arrayList = cacVar.f;
                HashSet hashSet = cacVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User Z1 = cacVar.getMessagesController().Z1(Long.valueOf(cacVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        cacVar.getMessagesController().d4(chat2, false);
                        cacVar.getMessagesController().d0(chat2.id, Z1);
                    }
                    cacVar.finishFragment();
                    return;
                }
                return;
            case 27:
                ((rac) obj).b.getImageReceiver().u0(false);
                return;
            case 28:
                ((qgc) obj).dismiss();
                return;
            default:
                zv1 zv1Var = ((bt1) obj).E;
                if (!zv1Var.getUserConfig().p() && ((chat = zv1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) zv1Var).currentAccount;
                    pk7.u1(i).Z3.edit().putInt("dialog_show_translate_count" + zv1Var.a(), 14).commit();
                    zv1Var.showDialog(new lv8((e) zv1Var, 13, false));
                } else {
                    zv1Var.getMessagesController().l4.L(zv1Var.a(), !bicVar.B(a));
                }
                zv1Var.Ed(true);
                return;
        }
    }
}
