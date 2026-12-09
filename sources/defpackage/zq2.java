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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class zq2 implements glc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zq2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, i0b i0bVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = i0bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                e eVar = (e) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                long j = ((TLRPC.Chat) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = we2.T(chat);
                int i2 = this.b;
                if (!T) {
                    de deVar = new de(3, null, eVar.getContext());
                    deVar.r(250L);
                    xi7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new ar2(deVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                xi7.s1(i2).Z2(-j2, j, false, booleanValue, new uz(eVar, j2, (byte) 1));
                return;
            case 1:
                y04 y04Var = (y04) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = y04Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    y04Var.dismiss();
                    e41.g(eVar2, new xbb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                o66 o66Var = (o66) obj2;
                ((g0b) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    e41 Q = m41.Y().Q(2131624012, 36, kh6.M0(2131749264, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && njc.t0 == i) {
                    o66Var.run();
                    return;
                } else {
                    e41 Q2 = m41.Y().Q(2131623990, 36, kh6.M0(2131749265, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                g76 g76Var = (g76) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    g76Var.run();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    m41 Y = m41.Y();
                    if (Y != null) {
                        lu2.u(null, 2131744320, Y, 2131624234, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == njc.h(launchActivity.P).e()) {
                        z = true;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.t0(new ProfileActivity(bundle, null));
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                i0b i0bVar = (i0b) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    b18.p(i, tL_starGiftUnique.slug, false);
                    b18.w(tL_starGiftUnique, kh6.a0(null, null, 2131749565, str2));
                    return;
                }
                s5b.v(i, false).O(tL_starGiftUnique.slug);
                i0bVar.run();
                b18.w(tL_starGiftUnique, kh6.a0(null, null, 2131749368, str2));
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                ndc ndcVar = (ndc) obj3;
                pa7 pa7Var = (pa7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (ndcVar.s() && ndcVar.b(pa7Var, photoViewer.n5)) {
                        boolean z2 = photoViewer.m5;
                        t7 t7Var = photoViewer.p0;
                        if (z2) {
                            t7Var.S(20);
                            photoViewer.p0.u(19);
                            return;
                        }
                        t7Var.S(19);
                        photoViewer.p0.u(20);
                        return;
                    }
                    photoViewer.p0.u(19);
                    photoViewer.p0.u(20);
                    return;
                }
                return;
            case 6:
                fu9 fu9Var = (fu9) obj4;
                vl0 vl0Var = (vl0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == fu9Var.J && fu9Var.y == vl0Var) {
                    Editable text = fu9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (em2 em2Var : (em2[]) text.getSpans(0, text.length(), em2.class)) {
                            text.removeSpan(em2Var);
                        }
                        em2[] em2VarArr = (em2[]) spannableString.getSpans(0, spannableString.length(), em2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < em2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(em2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(em2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(em2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        fu9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                h61 h61Var = (h61) obj4;
                Context context = (Context) obj3;
                iwb iwbVar = (iwb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h61Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(kh6.M0(2131744809, null), new wka(this.b, context, iwbVar, savedStarGift, (byte) 6), iwbVar, null));
                    h61Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.p0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((glc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public zq2(y04 y04Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = y04Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public zq2(g0b g0bVar, e eVar, int i, o66 o66Var) {
        this.a = (byte) 2;
        this.d = g0bVar;
        this.c = eVar;
        this.b = i;
        this.e = o66Var;
    }

    public zq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public zq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
