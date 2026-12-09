package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class yia extends FrameLayout implements fwb, zu7 {
    public final lf0 a;
    public final ny0 b;
    public final qf1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public yia(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        qf1 qf1Var = new qf1();
        this.c = qf1Var;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, k1f.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        qf1Var.j = false;
        qf1Var.n = 1.2f;
        lf0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = nwb.G6;
        nwb.x0(null, i, false);
        int i2 = nwb.d6;
        nwb.x0(null, i2, false);
        int i3 = nwb.Di;
        nwb.x0(null, i3, false);
        nwb.x0(null, i2, false);
        ic6 ic6Var = new ic6(context, null);
        addView(ic6Var, k1f.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        ic6Var.setGravity(1);
        lxb.X(ic6Var, i, null);
        ic6Var.setTextSize(1, 15.0f);
        lxb.G(ic6Var, nwb.J6, null);
        lxb.C(ic6Var, nwb.K6, null);
        String M0 = kh6.M0(2131753874, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            ic6Var.setMovementMethod(new xl((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new wgc(kh6.M0(2131753878, null), (fvb) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            ic6Var.setMovementMethod(new xl((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new wgc(kh6.M0(2131753868, null), (fvb) null), indexOf3, indexOf4 - 1, 33);
        }
        ic6Var.setText(spannableStringBuilder);
        ny0 ny0Var = new ny0((byte) 6, context, this);
        this.b = ny0Var;
        ny0Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        ny0Var.setGravity(17);
        ny0Var.setTextSize(1, 14.0f);
        ny0Var.setTypeface(bm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) kh6.M0(2131748652, null));
        spannableStringBuilder3.setSpan(new wo2(0, getContext().getDrawable(2131232256)), 0, 1, 0);
        ny0Var.setText(spannableStringBuilder3);
        lxb.X(ny0Var, nwb.Hi, null);
        int M = bm.M(24.0f);
        int x0 = nwb.x0(null, i3, false);
        int x02 = nwb.x0(null, nwb.Fi, false);
        ny0Var.setBackground(nwb.i0(M, M, M, M, x0, x02, x02));
        ny0Var.setOnClickListener(new zt8(this, (byte) 26));
        addView(ny0Var, k1f.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
        a();
    }

    public final void a() {
        int i;
        TLRPC.Document document;
        int i2;
        boolean z;
        int i3;
        SessionsActivity sessionsActivity = this.f;
        i = ((e) sessionsActivity).currentAccount;
        TLRPC.TL_messages_stickerSet q0 = dy6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = dy6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        tob tobVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            tobVar = vr3.d(document.thumbs, nwb.c7, 0.2f, false);
        }
        tob tobVar2 = tobVar;
        if (tobVar2 != null) {
            tobVar2.e = 512;
            tobVar2.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            dy6 d0 = dy6.d0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            d0.e1("tg_placeholders_android", false, z);
            return;
        }
        ws5 b = ws5.b(document);
        lf0 lf0Var = this.a;
        lf0Var.o(b, "130_130", "tgs", tobVar2, tL_messages_stickerSet);
        lf0Var.getImageReceiver().M(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        dv7.f(i).b(this, dv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        dv7.f(i).n(this, dv7.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = nwb.x0(null, nwb.Di, false);
            int x02 = nwb.x0(null, nwb.Fi, false);
            ny0 ny0Var = this.b;
            if (ny0Var != null && (x0 != this.d || x02 != this.e)) {
                this.d = x0;
                this.e = x02;
                int M = bm.M(24.0f);
                ny0Var.setBackground(nwb.i0(M, M, M, M, x0, x02, x02));
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
