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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class wf2 implements vhc {
    public final byte a;
    public final Object b;

    public wf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        boolean z;
        qec qecVar;
        Editable editable;
        TL_account.TL_connectedBot tL_connectedBot;
        TLRPC.User X1;
        TL_account.TL_businessBotRights makeDefault;
        boolean z2;
        qec qecVar2;
        byte b = this.a;
        String str = "";
        xk0 xk0Var = null;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dg2 dg2Var = (dg2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        dg2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new m04(dg2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    return;
                }
                return;
            case 1:
                w7 w7Var = (w7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = w7Var.G;
                w7Var.a0 = false;
                w7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                w7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = w7Var.n;
                if (matrix == null) {
                    w7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                w7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = w7Var.n;
                int[] iArr = w7Var.r;
                matrix2.postTranslate(-iArr[0], -iArr[1]);
                w7Var.h.setLocalMatrix(w7Var.n);
                paint.setShader(w7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w7Var.invalidate();
                return;
            case 2:
                hd hdVar = (hd) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    if (hdVar.G0 == null) {
                        hdVar.G0 = new Paint(1);
                    }
                    hdVar.D0 = bitmap2;
                    Bitmap bitmap3 = hdVar.D0;
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode2, tileMode2);
                    hdVar.F0 = bitmapShader;
                    hdVar.G0.setShader(bitmapShader);
                    Matrix matrix3 = new Matrix();
                    hdVar.E0 = matrix3;
                    matrix3.postScale(8.0f, 8.0f);
                    Matrix matrix4 = hdVar.E0;
                    int[] iArr2 = hdVar.y0;
                    matrix4.postTranslate(-iArr2[0], -iArr2[1]);
                    hdVar.F0.setLocalMatrix(hdVar.E0);
                    hdVar.b1.invalidate();
                    return;
                }
                return;
            case 3:
                Object[] objArr = (Object[]) obj;
                ((yd) obj2).run();
                return;
            case 4:
                o oVar = ((rw) obj2).L;
                if (((Integer) obj).intValue() - gl.n > gl.M(20.0f)) {
                    z3 = true;
                }
                oVar.p0 = z3;
                return;
            case 5:
                HashMap hashMap = ((vm0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                z77 z77Var = (z77) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = z77Var.k.media;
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
                long j = z77Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = jn0.b(z77Var);
                    TLRPC.Chat M0 = fg7.s1(dgc.t0).M0(Long.valueOf(-z77Var.Z0()));
                    if (M0 != null && ae2.V(M0)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o21 o21Var = new o21(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        o21Var.g(2131623982, 30, 30, new String[0]);
                        o21Var.b.setText(ue6.M0(2131753356, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            o21Var.g(2131624029, 30, 30, new String[0]);
                            o21Var.b.setText(ue6.M0(2131753354, null));
                        } else {
                            o21Var.g(2131623982, 30, 30, new String[0]);
                            o21Var.b.setText(ue6.M0(2131753355, null));
                        }
                    }
                    o21Var.b.setSingleLine(false);
                    o21Var.b.setMaxLines(2);
                    f31 f31Var = new f31(Q.getResourceProvider(), Q.getParentActivity(), true);
                    f31Var.e(ue6.M0(2131748756, null));
                    f31Var.b = new ge7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    o21Var.setButton(f31Var);
                    h31.g(Q, o21Var, 2750).j();
                    return;
                }
                return;
            case 7:
                gp0 gp0Var = (gp0) obj2;
                ArrayList arrayList = gp0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                vec vecVar = gp0Var.a;
                if (vecVar != null && (qecVar = vecVar.g3) != null) {
                    qecVar.O(true);
                    return;
                }
                return;
            case 8:
                vr0 vr0Var = (vr0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = vr0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    vr0Var.i(true);
                }
                gl.e3(new j30(vr0Var, str2, (byte) 15), 120L);
                return;
            case 9:
                yv0 yv0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                yv0Var.c(sb.toString());
                return;
            case 10:
                s41 s41Var = (s41) obj2;
                if (((Integer) obj).intValue() <= gl.M(20.0f)) {
                    z4 = false;
                }
                if (s41Var.G != z4) {
                    s41Var.G = z4;
                    if (!z4) {
                        s41Var.a.C0(0);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ((dc1) obj2).x(((Integer) obj).intValue());
                return;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                xb1 xb1Var = ((hc1) obj2).f;
                xb1Var.setText(charSequence);
                xb1Var.A(charSequence.length(), charSequence.length());
                return;
            case 13:
                ((sc1) obj2).H(((Long) obj).longValue());
                return;
            case 14:
                gl.d3(new l31((hh1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 22));
                return;
            case 15:
                gl.d3(new l31((wj1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 28));
                return;
            case 16:
                ((lm9) obj2).a((gn3) obj);
                return;
            case 17:
                ((etc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u62) obj2).x;
                chatAttachAlertPhotoLayout.K0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                return;
            case 19:
                Object[] objArr2 = (Object[]) obj;
                gl.e0(((g82) obj2).L, new mm0((byte) 6));
                return;
            case 20:
                zm9 zm9Var = (zm9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = zm9Var.b;
                int i2 = zm9Var.a;
                in9 in9Var = zm9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = in9Var.t3;
                    ArrayList arrayList4 = in9Var.t3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        vl9 vl9Var = in9Var.R3;
                        if (vl9Var != null) {
                            vl9Var.d();
                        }
                        wm9 wm9Var = in9Var.v3;
                        if (wm9Var != null) {
                            wm9Var.e(false);
                        }
                        xk0 xk0Var2 = (xk0) arrayList4.get(i2);
                        xk0 xk0Var3 = (xk0) arrayList4.get(i);
                        if (!in9.C3(xk0Var2.b)) {
                            editable = "";
                        } else {
                            editable = in9Var.V4(xk0Var2);
                        }
                        Editable editable2 = str;
                        if (in9.C3(xk0Var3.b)) {
                            editable2 = in9Var.V4(xk0Var3);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editable.subSequence(0, Math.max(0, Math.min(zm9Var.c, editable.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(editable2.subSequence(Math.max(0, Math.min(zm9Var.d, editable2.length())), editable2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        in9.Y2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            er9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new xk0(pageblockparagraph, xk0Var2.c, xk0Var2.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                xk0 xk0Var4 = (xk0) arrayList5.get(0);
                                if (in9.C3(xk0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) er9.z(xk0Var4.b));
                                    er9.b(xk0Var4.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    er9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new xk0(pageblockparagraph2, xk0Var2.c, xk0Var2.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                xk0 xk0Var5 = (xk0) m00.g(1, arrayList5);
                                if (in9.C3(xk0Var5.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(er9.z(xk0Var5.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    er9.b(xk0Var5.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    er9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new xk0(pageblockparagraph3, xk0Var3.c, xk0Var3.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = in9Var.s3;
                        if (richMessage2 == null) {
                            in9Var.s3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                in9Var.s3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            in9Var.C4((xk0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        in9Var.z4();
                        in9Var.g3.O(false);
                        vl9 vl9Var2 = in9Var.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.h();
                        }
                        in9Var.p3.onContentChanged();
                        if (!arrayList5.isEmpty()) {
                            xk0Var = (xk0) m00.g(1, arrayList5);
                        }
                        in9Var.post(new b49(zm9Var, xk0Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((s82) obj2).a.K.W1((TL_iv.RichMessage) obj);
                return;
            case 22:
                ((se2) obj2).e.T = (String) obj;
                return;
            case 23:
                eh2 eh2Var = ((ah2) obj2).d;
                eh2Var.A1 = ((Integer) obj).intValue();
                gl.V3(eh2Var.r0, eh2Var.c);
                return;
            case 24:
                oh2 oh2Var = (oh2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                oh2Var.H = connectedbots;
                if (connectedbots != null && !connectedbots.connected_bots.isEmpty()) {
                    tL_connectedBot = oh2Var.H.connected_bots.get(0);
                } else {
                    tL_connectedBot = null;
                }
                oh2Var.I = tL_connectedBot;
                if (tL_connectedBot == null) {
                    X1 = null;
                } else {
                    X1 = oh2Var.getMessagesController().X1(Long.valueOf(oh2Var.I.bot_id));
                }
                oh2Var.N = X1;
                TL_account.TL_connectedBot tL_connectedBot2 = oh2Var.I;
                if (tL_connectedBot2 != null) {
                    makeDefault = TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights);
                } else {
                    makeDefault = TL_account.TL_businessBotRights.makeDefault();
                }
                oh2Var.K = makeDefault;
                TL_account.TL_connectedBot tL_connectedBot3 = oh2Var.I;
                if (tL_connectedBot3 != null) {
                    z2 = tL_connectedBot3.recipients.exclude_selected;
                } else {
                    z2 = true;
                }
                oh2Var.J = z2;
                g51 g51Var = oh2Var.w;
                if (g51Var != null) {
                    if (tL_connectedBot3 != null) {
                        tL_businessBotRecipients = tL_connectedBot3.recipients;
                    }
                    g51Var.i(tL_businessBotRecipients);
                }
                vec vecVar2 = oh2Var.c;
                if (vecVar2 != null && (qecVar2 = vecVar2.g3) != null) {
                    qecVar2.O(true);
                }
                oh2Var.a0(true);
                oh2Var.U = true;
                return;
            case 25:
                nm2 nm2Var = (nm2) obj2;
                nm2Var.k0.n.P = ((Float) obj).floatValue();
                mm2 mm2Var = nm2Var.k0;
                lm2 lm2Var = mm2Var.d;
                if (lm2Var != null) {
                    lm2Var.setVolume(mm2Var.n.P);
                    return;
                }
                return;
            case 26:
                to2 to2Var = (to2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = to2Var.n;
                z3 = (arrayList9 == null || arrayList9.isEmpty()) ? true : true;
                to2Var.n = arrayList8;
                vec vecVar3 = to2Var.f;
                if (vecVar3 != null) {
                    vecVar3.g3.O(z3);
                    return;
                }
                return;
            case 27:
                ((fv2) obj2).c0((TL_account.TL_birthday) obj);
                return;
            default:
                ((vz2) obj2).V0((Pair) obj);
                return;
        }
    }
}
