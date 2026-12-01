package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class wfa extends FrameLayout implements xsb, kr7 {
    public final ne0 a;
    public final qx0 b;
    public final te1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public wfa(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        te1 te1Var = new te1();
        this.c = te1Var;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        addView(ne0Var, vxe.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        te1Var.j = false;
        te1Var.n = 1.2f;
        ne0Var.setOnClickListener(new g6(this, (byte) 14));
        int i = etb.G6;
        etb.w0(null, i, false);
        int i2 = etb.d6;
        etb.w0(null, i2, false);
        int i3 = etb.Fi;
        etb.w0(null, i3, false);
        etb.w0(null, i2, false);
        t96 t96Var = new t96(context, null);
        addView(t96Var, vxe.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        t96Var.setGravity(1);
        cub.X(t96Var, i, null);
        t96Var.setTextSize(1, 15.0f);
        cub.G(t96Var, etb.J6, null);
        cub.C(t96Var, etb.K6, null);
        String M0 = ue6.M0(2131753874, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            t96Var.setMovementMethod(new cl((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new ldc(ue6.M0(2131753878, null), (wrb) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            t96Var.setMovementMethod(new cl((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new ldc(ue6.M0(2131753868, null), (wrb) null), indexOf3, indexOf4 - 1, 33);
        }
        t96Var.setText(spannableStringBuilder);
        qx0 qx0Var = new qx0((byte) 6, context, this);
        this.b = qx0Var;
        qx0Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        qx0Var.setGravity(17);
        qx0Var.setTextSize(1, 14.0f);
        qx0Var.setTypeface(gl.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) ue6.M0(2131748663, null));
        spannableStringBuilder3.setSpan(new zn2(0, getContext().getDrawable(2131232254)), 0, 1, 0);
        qx0Var.setText(spannableStringBuilder3);
        cub.X(qx0Var, etb.Ji, null);
        int M = gl.M(24.0f);
        int w0 = etb.w0(null, i3, false);
        int w02 = etb.w0(null, etb.Hi, false);
        qx0Var.setBackground(etb.i0(M, M, M, M, w0, w02, w02));
        qx0Var.setOnClickListener(new is8(this, (byte) 23));
        addView(qx0Var, vxe.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet q0 = nv6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = nv6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        jlb jlbVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            jlbVar = rq3.d(document.thumbs, etb.c7, 0.2f, false);
        }
        jlb jlbVar2 = jlbVar;
        if (jlbVar2 != null) {
            jlbVar2.e = 512;
            jlbVar2.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            nv6 d0 = nv6.d0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            d0.e1("tg_placeholders_android", false, z);
            return;
        }
        iq5 b = iq5.b(document);
        ne0 ne0Var = this.a;
        ne0Var.o(b, "130_130", "tgs", jlbVar2, tL_messages_stickerSet);
        ne0Var.getImageReceiver().M(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        or7.f(i).b(this, or7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        or7.f(i).n(this, or7.y0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = etb.w0(null, etb.Fi, false);
            int w02 = etb.w0(null, etb.Hi, false);
            qx0 qx0Var = this.b;
            if (qx0Var != null && (w0 != this.d || w02 != this.e)) {
                this.d = w0;
                this.e = w02;
                int M = gl.M(24.0f);
                qx0Var.setBackground(etb.i0(M, M, M, M, w0, w02, w02));
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
