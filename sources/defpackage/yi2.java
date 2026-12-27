package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class yi2 implements qhe {
    public final byte a;
    public final Object b;

    public yi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        wde wdeVar;
        int[] iArr;
        String str;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User b2;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        wde wdeVar2;
        byte b = this.a;
        String str2 = "";
        jn0 jn0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fj2 fj2Var = (fj2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        fj2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new b64(fj2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    return;
                }
                return;
            case 1:
                y7 y7Var = (y7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = y7Var.J;
                y7Var.d0 = false;
                y7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                y7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = y7Var.n;
                if (matrix == null) {
                    y7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                y7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = y7Var.n;
                int[] iArr2 = y7Var.r;
                matrix2.postTranslate(-iArr2[0], -iArr2[1]);
                y7Var.h.setLocalMatrix(y7Var.n);
                paint.setShader(y7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                return;
            case 2:
                Object[] objArr = (Object[]) obj;
                ((bf) obj2).run();
                return;
            case 3:
                o oVar = ((qy) obj2).O;
                if (((Integer) obj).intValue() - an.n > an.M(20.0f)) {
                    z3 = true;
                }
                oVar.s0 = z3;
                return;
            case 4:
                HashMap hashMap = ((gp0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                vh7 vh7Var = (vh7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = vh7Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults) {
                    TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia;
                    tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                    tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                    tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                    tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                    tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                    tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                    if ((tL_messageMediaGiveawayResults.flags & 32) != 0) {
                        tL_messageMediaGiveaway.flags |= 32;
                        tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                    }
                } else {
                    tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia;
                }
                TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
                long j = vh7Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b3 = tp0.b(vh7Var);
                    TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-vh7Var.d1()));
                    if (O0 != null && yg2.V(O0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    x41 x41Var = new x41(R.getParentActivity(), R.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        x41Var.g(2131623982, 30, 30, new String[0]);
                        x41Var.b.setText(qo6.M0(2131753326, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            x41Var.g(2131624029, 30, 30, new String[0]);
                            x41Var.b.setText(qo6.M0(2131753324, null));
                        } else {
                            x41Var.g(2131623982, 30, 30, new String[0]);
                            x41Var.b.setText(qo6.M0(2131753325, null));
                        }
                    }
                    x41Var.b.setSingleLine(false);
                    x41Var.b.setMaxLines(2);
                    o51 o51Var = new o51(R.getResourceProvider(), R.getParentActivity(), true);
                    o51Var.e(qo6.M0(2131748649, null));
                    o51Var.b = new io7(payments_giveawayinfo, z, b3, j, tL_messageMediaGiveaway2, R);
                    x41Var.setButton(o51Var);
                    q51.g(R, x41Var, 2750).j();
                    return;
                }
                return;
            case 6:
                pr0 pr0Var = (pr0) obj2;
                ArrayList arrayList = pr0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                cee ceeVar = pr0Var.a;
                if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
                    wdeVar.O(true);
                    return;
                }
                return;
            case 7:
                cu0 cu0Var = (cu0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = cu0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    cu0Var.i(true);
                }
                an.i3(new y20(cu0Var, str3, (byte) 18), 120L);
                return;
            case 8:
                cy0 cy0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                cy0Var.c(sb.toString());
                return;
            case 9:
                a71 a71Var = (a71) obj2;
                if (((Integer) obj).intValue() <= an.M(20.0f)) {
                    z4 = false;
                }
                if (a71Var.J != z4) {
                    a71Var.J = z4;
                    if (!z4) {
                        a71Var.a.E0(0);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((ne1) obj2).x(((Integer) obj).intValue());
                return;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                he1 he1Var = ((re1) obj2).f;
                he1Var.setText(charSequence);
                he1Var.A(charSequence.length(), charSequence.length());
                return;
            case 12:
                ((df1) obj2).J0(((Long) obj).longValue());
                return;
            case 13:
                an.h3(new b31((rj1) obj2, (opc) obj, (byte) 25));
                return;
            case 14:
                an.h3(new xk1((jm1) obj2, (opc) obj, (byte) 1));
                return;
            case 15:
                r17 r17Var = (r17) obj2;
                jue jueVar = (jue) obj;
                float f = ChatActivityEnterView.s9;
                if (jueVar != null) {
                    str = jueVar.a;
                    iArr = jueVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!r17Var.a) {
                    r17Var.a = true;
                    r17Var.b = str;
                    r17Var.c = iArr;
                    pf5 pf5Var = r17Var.d;
                    r17Var.d = null;
                    if (pf5Var != null) {
                        pf5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((oue) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 17:
                ((gue) obj2).a((hs3) obj);
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((g92) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                an.e0(((ta2) obj2).O, new wo0((byte) 6));
                return;
            case 20:
                lz9 lz9Var = (lz9) obj2;
                r7c r7cVar = (r7c) obj;
                int i = lz9Var.b;
                int i2 = lz9Var.a;
                uz9 uz9Var = lz9Var.e;
                if (r7cVar != null) {
                    ArrayList arrayList3 = uz9Var.w3;
                    ArrayList arrayList4 = uz9Var.w3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        iy9 iy9Var = uz9Var.U3;
                        if (iy9Var != null) {
                            iy9Var.d();
                        }
                        iz9 iz9Var = uz9Var.y3;
                        if (iz9Var != null) {
                            iz9Var.e(false);
                        }
                        jn0 jn0Var2 = (jn0) arrayList4.get(i2);
                        jn0 jn0Var3 = (jn0) arrayList4.get(i);
                        if (!uz9.F3(jn0Var2.b)) {
                            editable = "";
                        } else {
                            editable = uz9Var.Y4(jn0Var2);
                        }
                        Editable editable2 = str2;
                        if (uz9.F3(jn0Var3.b)) {
                            editable2 = uz9Var.Y4(jn0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(lz9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(lz9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        uz9.b3(arrayList5, r7cVar.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            p3a.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new jn0(pageblockparagraph, jn0Var2.c, jn0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                jn0 jn0Var4 = (jn0) arrayList5.get(0);
                                if (uz9.F3(jn0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) p3a.z(jn0Var4.b));
                                    p3a.b(jn0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    p3a.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new jn0(pageblockparagraph2, jn0Var2.c, jn0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                jn0 jn0Var5 = (jn0) w50.g(1, arrayList5);
                                if (uz9.F3(jn0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(p3a.z(jn0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    p3a.b(jn0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    p3a.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new jn0(pageblockparagraph3, jn0Var3.c, jn0Var3.d));
                                }
                            }
                        }
                        r7c r7cVar2 = uz9Var.v3;
                        if (r7cVar2 == null) {
                            uz9Var.v3 = r7cVar;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = r7cVar.photos;
                            if (arrayList6 != null) {
                                r7cVar2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = r7cVar.documents;
                            if (arrayList7 != null) {
                                uz9Var.v3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            uz9Var.F4((jn0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        uz9Var.C4();
                        uz9Var.j3.O(false);
                        iy9 iy9Var2 = uz9Var.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.h();
                        }
                        uz9Var.s3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            jn0Var = (jn0) w50.g(1, arrayList5);
                        }
                        uz9Var.post(new wy9(lz9Var, jn0Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((ib2) ((xv6) obj2).a).N.Z1((r7c) obj);
                return;
            case 22:
                ((th2) obj2).e.W = (String) obj;
                return;
            case 23:
                hk2 hk2Var = ((dk2) obj2).d;
                hk2Var.D1 = ((Integer) obj).intValue();
                an.Z3(hk2Var.u0, hk2Var.c);
                return;
            case 24:
                uk2 uk2Var = (uk2) obj2;
                zgc zgcVar = (zgc) obj;
                uk2Var.K = zgcVar;
                if (zgcVar != null && !zgcVar.connected_bots.isEmpty()) {
                    tL_connectedBot = uk2Var.K.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                uk2Var.L = tL_connectedBot;
                if (tL_connectedBot == null) {
                    b2 = null;
                } else {
                    b2 = uk2Var.getMessagesController().b2(Long.valueOf(uk2Var.L.bot_id));
                }
                uk2Var.Q = b2;
                TL_account.TL_connectedBot tL_connectedBot2 = uk2Var.L;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                uk2Var.N = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = uk2Var.L;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                uk2Var.M = z2;
                o71 o71Var = uk2Var.w;
                if (o71Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    o71Var.i(tL_businessBotRecipients);
                }
                cee ceeVar2 = uk2Var.c;
                if (ceeVar2 != null && (wdeVar2 = ceeVar2.j3) != null) {
                    wdeVar2.O(true);
                }
                uk2Var.i0(true);
                uk2Var.X = true;
                return;
            case 25:
                tp2 tp2Var = (tp2) obj2;
                tp2Var.n0.n.P = ((Float) obj).floatValue();
                sp2 sp2Var = tp2Var.n0;
                rp2 rp2Var = sp2Var.d;
                if (rp2Var != null) {
                    rp2Var.setVolume(sp2Var.n.P);
                    return;
                }
                return;
            case 26:
                bs2 bs2Var = (bs2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = bs2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                bs2Var.n = arrayList8;
                cee ceeVar3 = bs2Var.f;
                if (ceeVar3 != null) {
                    ceeVar3.j3.O(z3);
                    return;
                }
                return;
            case 27:
                ((ty2) obj2).k0((TL_account.TL_birthday) obj);
                return;
            case 28:
                ((h33) obj2).W0((Pair) obj);
                return;
            default:
                Object[] objArr3 = (Object[]) obj;
                ((vl3) obj2).k0(true);
                return;
        }
    }
}
