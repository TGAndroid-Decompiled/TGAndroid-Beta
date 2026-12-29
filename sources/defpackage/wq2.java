package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class wq2 implements ubf {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wq2(ubf ubfVar, e eVar, int i, j38 j38Var) {
        this.a = (byte) 2;
        this.d = ubfVar;
        this.c = eVar;
        this.b = i;
        this.e = j38Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                e eVar = (e) obj4;
                bxb bxbVar = (bxb) obj3;
                long j = ((bxb) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = qe2.T(bxbVar);
                int i2 = this.b;
                if (!T) {
                    ze zeVar = new ze(3, null, eVar.getContext());
                    zeVar.r(250L);
                    mk7.w1(i2).R(eVar.getParentActivity(), bxbVar.id, eVar, new xq2(zeVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = bxbVar.id;
                mk7.w1(i2).b3(-j2, j, false, booleanValue, new j00(eVar, j2, (byte) 1));
                return;
            case 1:
                f24 f24Var = (f24) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = f24Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    f24Var.dismiss();
                    o41.g(eVar2, new gdb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                j38 j38Var = (j38) obj2;
                ((ubf) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    o41 Q = v41.Y().Q(2131624012, 36, fj6.M0(2131749168, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.T() == eVar3 && t9f.w0 == i) {
                    j38Var.run();
                    return;
                } else {
                    o41 Q2 = v41.Y().Q(2131623990, 36, fj6.M0(2131749169, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                m66 m66Var = (m66) obj3;
                Long l = (Long) obj2;
                puc pucVar = (puc) obj;
                String str = LaunchActivity.I1;
                try {
                    m66Var.run();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                LaunchActivity.R();
                if (pucVar == null) {
                    v41 Y = v41.Y();
                    if (Y != null) {
                        eu2.v(null, 2131744150, Y, 2131624248, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() != t9f.h(launchActivity.S).e()) {
                        z = false;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.u0(new ProfileActivity(bundle, null));
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                w1b w1bVar = (w1b) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    v38.q(i, tL_starGiftUnique.slug, false);
                    v38.x(tL_starGiftUnique, fj6.a0(null, null, 2131749484, str2), null);
                    return;
                }
                h7b.v(i, false).O(tL_starGiftUnique.slug);
                w1bVar.run();
                v38.x(tL_starGiftUnique, fj6.a0(null, null, 2131749284, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                x3f x3fVar = (x3f) obj3;
                dc7 dc7Var = (dc7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (x3fVar.w() && x3fVar.c(dc7Var, photoViewer.q5)) {
                        boolean z2 = photoViewer.p5;
                        r7 r7Var = photoViewer.s0;
                        if (z2) {
                            r7Var.T(20);
                            photoViewer.s0.u(19);
                            return;
                        }
                        r7Var.T(19);
                        photoViewer.s0.u(20);
                        return;
                    }
                    photoViewer.s0.u(19);
                    photoViewer.s0.u(20);
                    return;
                }
                return;
            case 6:
                bw9 bw9Var = (bw9) obj4;
                nm0 nm0Var = (nm0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == bw9Var.M && bw9Var.y == nm0Var) {
                    Editable text = bw9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (zl2 zl2Var : (zl2[]) text.getSpans(0, text.length(), zl2.class)) {
                            text.removeSpan(zl2Var);
                        }
                        zl2[] zl2VarArr = (zl2[]) spannableString.getSpans(0, spannableString.length(), zl2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < zl2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(zl2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(zl2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(zl2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        bw9Var.L = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                v4b v4bVar = (v4b) obj4;
                wy6 wy6Var = (wy6) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    v4bVar.u2();
                    wy6Var.a(Boolean.FALSE);
                    return;
                }
                nm.i3(new kr1(tL_starGiftUnique2.slug, this.b, new yn9(v4bVar, wy6Var, (byte) 16), 0, (byte) 12), v4b.E3[0]);
                return;
            case 8:
                v4b v4bVar2 = (v4b) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                wy6 wy6Var2 = (wy6) obj2;
                if (((Boolean) obj).booleanValue()) {
                    v4bVar2.g2(arrayList2, i + 1, wy6Var2);
                    return;
                }
                return;
            case 9:
                s61 s61Var = (s61) obj4;
                Context context = (Context) obj3;
                ule uleVar = (ule) obj2;
                voc vocVar = (voc) obj;
                if (vocVar != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s61Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) t61.b(fj6.M0(2131744639, null), new xma(this.b, context, uleVar, vocVar, (byte) 7), uleVar, null));
                    s61Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            case 10:
                h2f h2fVar = (h2f) obj4;
                String str5 = (String) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj2;
                String str6 = (String) obj;
                int i4 = h2fVar.R1;
                int i5 = this.b;
                if (i5 == i4) {
                    String i6 = LocalTranslate.i(str6);
                    if (i6 == null) {
                        if (h2fVar.N1) {
                            h2fVar.dismiss();
                            return;
                        }
                        a2f a2fVar = h2fVar.v1.f;
                        String str7 = h2fVar.u1;
                        h2fVar.t1 = str7;
                        a2fVar.setText(h2f.H0(str7, null, null));
                        return;
                    } else if (i6.equals(str5)) {
                        h2fVar.N1 = false;
                        h2fVar.y1.setText(h2fVar.J0(tL_textWithEntities));
                        h2fVar.S0();
                        h2fVar.G1.D(h2fVar.x1);
                        return;
                    } else {
                        LocalTranslate.d(i6, str5, new n1f(h2fVar, i5, tL_textWithEntities, i6, str5, (byte) 0), new o1f(h2fVar, i5, (byte) 0));
                        return;
                    }
                }
                return;
            case 11:
                u28 u28Var = (u28) obj3;
                na5 na5Var = (na5) obj2;
                ubf ubfVar = (ubf) obj;
                if (zaf.c(i, (String) obj4)) {
                    u28Var.dismiss();
                    ubfVar.a(null);
                    return;
                }
                ubfVar.a(na5Var);
                return;
            case 12:
                String str8 = (String) obj4;
                k2d k2dVar = (k2d) obj3;
                u28 u28Var2 = (u28) obj2;
                String str9 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str9)) {
                    zaf.h(i, str8, k2dVar.id);
                    yaf.j(yaf.k(), str9);
                    return;
                }
                zaf.a(i, str8);
                yaf.j(u28Var2.i(), str9);
                return;
            default:
                DictationAsr.F0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((ubf) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public wq2(dz0 dz0Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = dz0Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public wq2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public wq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public wq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
