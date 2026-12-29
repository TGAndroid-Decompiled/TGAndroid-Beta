package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class zka extends FrameLayout implements rle, ax7 {
    public final cg0 a;
    public final vy0 b;
    public final vf1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public zka(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        vf1 vf1Var = new vf1();
        this.c = vf1Var;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, euh.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        vf1Var.j = false;
        vf1Var.n = 1.2f;
        cg0Var.setOnClickListener(new g6(this, (byte) 16));
        int i = yle.A6;
        yle.v0(null, i, false);
        int i2 = yle.X5;
        yle.v0(null, i2, false);
        int i3 = yle.xi;
        yle.v0(null, i3, false);
        yle.v0(null, i2, false);
        od6 od6Var = new od6(context, null);
        addView(od6Var, euh.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        od6Var.setGravity(1);
        ane.X(od6Var, i, null);
        od6Var.setTextSize(1, 15.0f);
        ane.G(od6Var, yle.D6, null);
        ane.C(od6Var, yle.E6, null);
        String M0 = fj6.M0(2131753843, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            od6Var.setMovementMethod(new jm((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new z6f(fj6.M0(2131753847, null), (oke) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            od6Var.setMovementMethod(new jm((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new z6f(fj6.M0(2131753837, null), (oke) null), indexOf3, indexOf4 - 1, 33);
        }
        od6Var.setText(spannableStringBuilder);
        vy0 vy0Var = new vy0((byte) 6, context, this);
        this.b = vy0Var;
        vy0Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        vy0Var.setGravity(17);
        vy0Var.setTextSize(1, 14.0f);
        vy0Var.setTypeface(nm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) fj6.M0(2131748553, null));
        spannableStringBuilder3.setSpan(new to2(0, getContext().getDrawable(2131232261)), 0, 1, 0);
        vy0Var.setText(spannableStringBuilder3);
        ane.X(vy0Var, yle.Bi, null);
        int M = nm.M(24.0f);
        int v0 = yle.v0(null, i3, false);
        int v02 = yle.v0(null, yle.zi, false);
        vy0Var.setBackground(yle.h0(M, M, M, M, v0, v02, v02));
        vy0Var.setOnClickListener(new yka(this, (byte) 0));
        addView(vy0Var, euh.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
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
        TLRPC.TL_messages_stickerSet r0 = zz6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            r0 = zz6.e0(i3).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        tqb tqbVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            tqbVar = bt3.d(document.thumbs, yle.W6, 0.2f, false);
        }
        tqb tqbVar2 = tqbVar;
        if (tqbVar2 != null) {
            tqbVar2.d = 512;
            tqbVar2.e = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            zz6 e0 = zz6.e0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            e0.f1("tg_placeholders_android", false, z);
            return;
        }
        au5 b = au5.b(document);
        cg0 cg0Var = this.a;
        cg0Var.o(b, "130_130", "tgs", tqbVar2, tL_messages_stickerSet);
        cg0Var.getImageReceiver().L(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        ex7.f(i).b(this, ex7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        ex7.f(i).n(this, ex7.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = yle.v0(null, yle.xi, false);
            int v02 = yle.v0(null, yle.zi, false);
            vy0 vy0Var = this.b;
            if (vy0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = nm.M(24.0f);
                vy0Var.setBackground(yle.h0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
