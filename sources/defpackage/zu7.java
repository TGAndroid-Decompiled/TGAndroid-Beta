package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.LaunchActivity;
public final class zu7 extends h61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public zu7(je2 je2Var, int i, rxb rxbVar) {
        super(je2Var, i, rxbVar);
        this.g0 = new RadialProgress2(je2Var, null);
    }

    @Override
    public final boolean A() {
        return X(37);
    }

    @Override
    public final boolean B() {
        return Y();
    }

    @Override
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            if ((X(21) || X(22)) && this.s.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean G() {
        return X(22);
    }

    @Override
    public final void I(xa7 xa7Var, im1 im1Var) {
        md7 md7Var;
        ik ikVar;
        if (im1Var != null) {
            int i = xa7Var.D;
            ea2 ea2Var = this.a;
            if (i == 37) {
                ea2Var.playSoundEffect(0);
                e S = LaunchActivity.S();
                if (S != null) {
                    new ir2(S, ((TLRPC.TL_messageActionChangeCommunity) xa7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (Y && ((TLRPC.TL_messageActionSuggestedPostApproval) xa7Var.k.action).balance_too_low) {
                ea2Var.playSoundEffect(0);
                TLRPC.Message message = this.i.k;
                if (message != null) {
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        md7Var = md7.b(suggestedPost);
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                            TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                            md7Var = new md7(ik.m(tL_messageActionSuggestedPostApproval.price), tL_messageActionSuggestedPostApproval.schedule_date);
                        }
                    }
                    ikVar = md7Var.a;
                    if (ikVar == null && ikVar.a == jk.a) {
                        new v8b(ea2Var.getContext(), this.d, md7Var.a.a(), 13, ms4.h(i2, xa7.B0(this.i.k)), null, xa7.B0(this.i.k)).show();
                        return;
                    }
                }
                md7Var = null;
                ikVar = md7Var.a;
                if (ikVar == null) {
                }
            } else if (ij7.s1(i2).p4.get(xa7Var.k.local_id) == null) {
                if (this.O) {
                    im1Var.s(ea2Var);
                } else {
                    im1Var.F(ea2Var);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return !Y();
    }

    @Override
    public final void P(defpackage.xa7 r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu7.P(xa7, boolean):void");
    }

    @Override
    public final boolean S() {
        if (this.g0.i.q == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(xa7 xa7Var) {
        if (xa7Var.D == 37) {
            this.o = bm.M(52.0f);
        }
    }

    @Override
    public final boolean U(Drawable drawable) {
        if (drawable != this.l0 && !super.U(drawable)) {
            return false;
        }
        return true;
    }

    public final void V(Canvas canvas, float f, float f2) {
        canvas.save();
        canvas.translate((this.n - this.H.d.getWidth()) / 2.0f, 0.0f);
        g61 g61Var = this.H;
        g61Var.a = ((this.n - g61Var.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        g61 g61Var2 = this.H;
        AtomicReference atomicReference = g61Var2.g;
        StaticLayout staticLayout = g61Var2.d;
        ArrayList arrayList = g61Var2.f;
        ea2 ea2Var = this.a;
        zya.g(ea2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        g61 g61Var3 = this.H;
        bn.drawAnimatedEmojis(canvas, g61Var3.d, g61Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, ea2Var.P(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(xa7 xa7Var) {
        ij7 s1;
        String str;
        if (xa7Var != null) {
            try {
                if (xa7Var.D == 22 && (str = (s1 = ij7.s1(this.c)).L2) != null && TextUtils.equals(xa7Var.k.action.wallpaper.uploadingImage, str)) {
                    return s1.M2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                zf4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean X(int i) {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == i) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        xa7 xa7Var = this.i;
        if (xa7Var != null && (message = xa7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    @Override
    public final int a(int i, CharSequence charSequence) {
        int a;
        xa7 xa7Var = this.i;
        if (charSequence != null && xa7Var != null && xa7Var.D == 22 && xa7.B0(xa7Var.k) >= 0 && (a = sm5.a(charSequence, this.g)) < i && a > i / 5.0f) {
            return a;
        }
        return i;
    }

    @Override
    public final void l(CharSequence charSequence) {
        CharSequence V2;
        long B0;
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        boolean z2;
        CharSequence a0;
        CharSequence M0;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        CharSequence charSequence4;
        xa7 xa7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence5 = null;
        if (Y) {
            TLRPC.Message message = xa7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !bf2.z(i, 24, xa7.B0(message))) {
                charSequence5 = fi6.M0(2131744711, null);
            }
            if (charSequence instanceof Spannable) {
                charSequence4 = ef2.j0(charSequence, (TextPaint) this.a.U("paintChatActionText3"));
            } else {
                charSequence4 = charSequence;
            }
            n(null, null, charSequence4, false, charSequence5, 11, null, this.n, false);
            return;
        }
        int i2 = xa7Var.D;
        boolean z3 = false;
        long j = 0;
        if (i2 == 37) {
            TLRPC.Message message2 = xa7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = ri3.n(message2.peer_id);
            boolean U = bf2.U(i, -n);
            if (n > 0) {
                z3 = true;
            }
            String r = ri3.r(i, ri3.n(xa7Var.k.from_id));
            String r2 = ri3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) rr2.a(xa7Var, r2, r, U, z3));
            n(null, null, spannableStringBuilder, false, fi6.M0(2131749337, null), 11, null, this.n, true);
        } else if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) xa7Var.k.action;
            ij7 s1 = ij7.s1(i);
            if (!xa7Var.Q3()) {
                j = xa7.B0(xa7Var.k);
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j));
            if (!tL_messageActionSuggestProfilePhoto.video && ((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (X1.id == wkc.h(i).n) {
                TLRPC.User X12 = ij7.s1(i).X1(Long.valueOf(xa7.B0(xa7Var.k)));
                if (z2) {
                    a0 = fi6.a0(null, null, 2131754537, X12.first_name);
                } else {
                    a0 = fi6.a0(null, null, 2131754541, X12.first_name);
                }
            } else {
                String str = X1.first_name;
                if (z2) {
                    a0 = fi6.a0(null, null, 2131754535, str);
                } else {
                    a0 = fi6.a0(null, null, 2131754539, str);
                }
            }
            CharSequence charSequence6 = a0;
            if (!tL_messageActionSuggestProfilePhoto.video && ((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) {
                M0 = fi6.M0(2131743102, null);
            } else {
                M0 = fi6.M0(2131743094, null);
            }
            n(null, null, charSequence6, false, M0, 11, null, this.n, true);
        } else if (i2 == 22) {
            ij7 s12 = ij7.s1(i);
            if (xa7Var.Q3()) {
                B0 = 0;
            } else {
                B0 = xa7.B0(xa7Var.k);
            }
            TLRPC.User X13 = s12.X1(Long.valueOf(B0));
            if (xa7.B0(xa7Var.k) < 0) {
                charSequence2 = xa7Var.v;
            } else if (!xa7Var.Q3() && xa7Var.a5() && xa7Var.U2()) {
                CharSequence charSequence7 = xa7Var.v;
                charSequence5 = fi6.M0(2131745928, null);
                charSequence3 = charSequence7;
                z = false;
                n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
            } else if (X13 != null && X13.id == wkc.h(i).n) {
                charSequence2 = xa7Var.v;
            } else {
                charSequence2 = xa7Var.v;
                charSequence5 = fi6.M0(2131743093, null);
            }
            charSequence3 = charSequence2;
            z = true;
            n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
        } else if (xa7Var.A4()) {
            TLRPC.User X14 = ij7.s1(i).X1(Long.valueOf(xa7Var.k.media.user_id));
            if (X14.self) {
                V2 = bm.V2(fi6.a0(null, null, 2131743995, ij7.s1(i).X1(Long.valueOf(xa7.B0(xa7Var.k))).first_name));
            } else {
                V2 = bm.V2(fi6.a0(null, null, 2131744171, X14.first_name));
            }
            n(null, null, V2, false, fi6.M0(2131744172, null), 11, null, this.n, true);
        }
    }

    @Override
    public final boolean m() {
        return Y();
    }

    @Override
    public final boolean p(Canvas canvas, xa7 xa7Var, float f, float f2) {
        float b;
        float f3;
        boolean z;
        int i;
        float b2;
        int i2;
        int i3;
        RadialProgress2 radialProgress2 = this.g0;
        os6 os6Var = radialProgress2.j;
        os6 os6Var2 = radialProgress2.i;
        if (xa7Var.D != 22) {
            return false;
        }
        if (radialProgress2.c) {
            b = os6Var.b();
        } else {
            b = os6Var2.b();
        }
        if (b == 1.0f && os6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(bm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131754551, null));
            int indexOf = spannableStringBuilder.toString().indexOf("...");
            if (indexOf < 0) {
                indexOf = spannableStringBuilder.toString().indexOf("…");
                i2 = 1;
            } else {
                i2 = 3;
            }
            f3 = 1.0f;
            if (indexOf >= 0) {
                SpannableString spannableString = new SpannableString("…");
                okc okcVar = new okc();
                okcVar.r = true;
                z = true;
                okcVar.a = this.a;
                okcVar.n = false;
                spannableString.setSpan(okcVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i2 + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            g61 g61Var = this.H;
            if (g61Var == null) {
                i3 = z;
            } else {
                i3 = g61Var.c;
            }
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, i3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(xa7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String k = ms9.k(new StringBuilder(), (int) (W * 100.0f), "%");
            g61 g61Var2 = this.H;
            if (g61Var2 == null) {
                i = z;
            } else {
                i = g61Var2.c;
            }
            this.k0 = new StaticLayout(k, textPaint3, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (os6Var2.q == 4) {
            if (radialProgress2.c) {
                b2 = os6Var.b();
            } else {
                b2 = os6Var2.b();
            }
            int color = textPaint3.getColor();
            float f4 = f3 - b2;
            this.h0.setAlpha((int) (Color.alpha(color) * f4));
            textPaint3.setAlpha((int) (Color.alpha(color) * b2));
            textPaint3.linkColor = textPaint3.getColor();
            if (this.H != null) {
                float f5 = (b2 * 0.2f) + 0.8f;
                canvas.save();
                canvas.scale(f5, f5, this.n / 2.0f, this.H.d.getHeight() / 2.0f);
                V(canvas, f, f2);
                canvas.restore();
            }
            textPaint3.setAlpha((int) (Color.alpha(color) * f4));
            textPaint3.linkColor = textPaint3.getColor();
            float f6 = (f4 * 0.2f) + 0.8f;
            canvas.save();
            canvas.scale(f6, f6, this.n / 2.0f, this.i0.getHeight() / 2.0f);
            canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
            this.i0.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(0.0f, bm.M(4.0f) + this.i0.getHeight());
            canvas.scale(f6, f6, this.n / 2.0f, this.k0.getHeight() / 2.0f);
            canvas.translate((this.n - this.k0.getWidth()) / 2.0f, 0.0f);
            this.k0.draw(canvas);
            canvas.restore();
            textPaint3.setColor(color);
            textPaint3.linkColor = color;
            return z;
        }
        canvas.save();
        canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
        this.i0.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, bm.M(4.0f) + this.i0.getHeight());
        this.k0.draw(canvas);
        canvas.restore();
        return z;
    }

    @Override
    public final void q(Canvas canvas, xa7 xa7Var) {
        if (this.l0 != null) {
            canvas.save();
            canvas.translate(this.u, this.v);
            Path path = this.m0;
            if (path == null) {
                this.m0 = new Path();
            } else {
                path.rewind();
            }
            Path path2 = this.m0;
            float f = this.w / 2.0f;
            path2.addCircle(f, this.x / 2.0f, f, Path.Direction.CW);
            canvas.clipPath(this.m0);
            this.l0.setBounds(0, 0, (int) this.w, (int) this.x);
            this.l0.draw(canvas);
            canvas.restore();
        } else if (xa7Var.A4()) {
            canvas.save();
            canvas.translate(-this.k, -this.l);
            lgb lgbVar = this.a.I0;
            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
            lgbVar.d = messageMedia.storyItem;
            lgbVar.c = messageMedia.id;
            ogb.h(messageMedia.user_id, canvas, this.e, lgbVar);
            canvas.restore();
        } else {
            super.q(canvas, xa7Var);
        }
    }

    @Override
    public final void r(Canvas canvas, xa7 xa7Var) {
        if (xa7Var.D == 37) {
            yt3.a(canvas, vxb.P0, this.u + bm.M(26.0f), this.v + bm.M(26.0f), bm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, this.w + f, this.x + f2);
        int i = xa7Var.D;
        if (i == 21) {
            gu5 gu5Var = (gu5) ij7.s1(this.c).p4.get(xa7Var.k.local_id);
            if (gu5Var != null) {
                radialProgress2.n(true, gu5Var.X);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = bm.M(24.0f);
                radialProgress2.f(vxb.We, vxb.Xe, vxb.Ye, vxb.Ze);
                if (gu5Var.X == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
        } else if (i == 22) {
            float W = W(xa7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(bm.M(26.0f));
            radialProgress2.G = bm.M(24.0f);
            radialProgress2.f(vxb.We, vxb.Xe, vxb.Ye, vxb.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override
    public final int t(xa7 xa7Var) {
        float f;
        if (Y()) {
            return 0;
        }
        if (xa7Var.D == 37) {
            f = 52.0f;
        } else {
            f = 78.0f;
        }
        return bm.M(f);
    }

    @Override
    public final int u() {
        if (X(37)) {
            return bm.M(14.0f);
        }
        return super.u();
    }

    @Override
    public final float v() {
        if (X(37)) {
            return bm.M(2.0f);
        }
        return 0.0f;
    }

    @Override
    public final float w(xa7 xa7Var) {
        if (!bm.R1() && Y()) {
            return 1.2f;
        }
        return 1.0f;
    }
}
