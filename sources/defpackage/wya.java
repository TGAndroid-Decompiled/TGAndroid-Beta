package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wya extends wz0 {
    public static final int U1 = 0;
    public final qf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public rhc T1;

    public wya(final Context context, final int i, final ewb ewbVar, final y0 y0Var) {
        super(1, ewbVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        qf0 qf0Var = new qf0(context, i, ik.b, ewbVar);
        this.O1 = qf0Var;
        qf0Var.setScaleX(0.6f);
        qf0Var.setScaleY(0.6f);
        qf0Var.setAlpha(0.0f);
        this.c.addView(qf0Var, 0, b1f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        n7f.a(qf0Var);
        qf0Var.setOnClickListener(new uz(context, ewbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = li7.s1(i).q5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231066);
        linearLayout.addView(imageView, b1f.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = jwb.j5;
        TextView b = e9f.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131744814, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) jh6.M0(2131744813, null));
        spannableStringBuilder.setSpan(new ze6(ewbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, b1f.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = e9f.b(context, 14.0f, i4, false, null);
        gp9.q(b2, 17, null, 2131744815);
        linearLayout.addView(b2, b1f.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = e9f.b(context, 14.0f, jwb.L6, true, null);
        b3.setText(jh6.M0(2131744817, null));
        linearLayout2.addView(b3, b1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        qrb qrbVar = new qrb(context, ewbVar);
        linearLayout2.addView(qrbVar, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        qrbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        qrbVar.addView(tableRow2);
        lu luVar = new lu(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, ewbVar, qrbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) luVar.g(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) luVar.g(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) luVar.g(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) luVar.g(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) luVar.g(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) luVar.g(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) luVar.g(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = e9f.b(context, 14.0f, jwb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        wo2 wo2Var = new wo2(2131231066, 0);
        wo2Var.d = false;
        wo2Var.I = 0.8f;
        wo2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(wo2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(am.L2(jh6.M0(2131744816, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, b1f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, b1f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(am.M(42.0f), am.M(0.0f), am.M(42.0f), am.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final r18 r18Var = new r18(context, ewbVar);
        r18Var.setForceForceUseCenter(true);
        r18Var.setText(jh6.M0(2131744818, null));
        r18Var.setLeftPadding(am.M(36.0f));
        hxb.X(editTextBoldCursor, jwb.G6, ewbVar);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = am.M(16.0f);
        editTextBoldCursor.setPadding(am.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        hxb.C(editTextBoldCursor, jwb.lg, ewbVar);
        hxb.l(editTextBoldCursor, 36, jwb.mg, ewbVar);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new av0(r18Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, b1f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, b1f.p(-1, -2, 1.0f, 119));
        r18Var.e(editTextBoldCursor);
        r18Var.addView(linearLayout4, b1f.e(-1, -2, 48));
        linearLayout3.addView(r18Var, b1f.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        hxb.X(textView, jwb.A6, null);
        r18Var.addView(textView, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(t7b.L0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        mj0.h();
        sb.append(mj0.f("USD", 2, (long) ((j / 1.0E9d) * li7.s1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        r18Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new vya(i, editTextBoldCursor, r18Var, iArr, textView));
        r rVar = new r(context, ewbVar, editTextBoldCursor);
        long[] jArr = li7.s1(i).X3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout j2 = gp9.j(context, 0);
                int i7 = 0;
                float f2 = f;
                while (true) {
                    int i8 = i5 * 3;
                    if (i7 < Math.min(i6, jArr.length - i8)) {
                        View view = (View) rVar.a(Long.valueOf(jArr[i8 + i7]));
                        if (i7 == 2) {
                            i3 = 0;
                        } else {
                            i3 = 6;
                        }
                        j2.addView(view, b1f.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i7++;
                        i6 = 3;
                    }
                }
                this.Q1.addView(j2, b1f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                l61 l61Var = new l61(ewbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                wo2 wo2Var2 = new wo2(2131231981, 0);
                wo2Var2.s = am.M(f);
                spannableStringBuilder3.setSpan(wo2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) jh6.M0(2131744819, null));
                l61Var.i(spannableStringBuilder3, false, true);
                l61Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        double parseDouble;
                        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                        Editable text = editTextBoldCursor2.getText();
                        try {
                            if (TextUtils.isEmpty(text)) {
                                parseDouble = 0.0d;
                            } else {
                                parseDouble = Double.parseDouble(text.toString());
                            }
                            int i9 = i;
                            int i10 = (parseDouble > (li7.s1(i9).n4.X2.f() / 1.0E9d) ? 1 : (parseDouble == (li7.s1(i9).n4.X2.f() / 1.0E9d) ? 0 : -1));
                            r18 r18Var2 = r18Var;
                            int[] iArr2 = iArr;
                            if (i10 > 0) {
                                editTextBoldCursor2.setText(Double.toString(li7.s1(i9).n4.X2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i11 = -iArr2[0];
                                iArr2[0] = i11;
                                am.D3(i11, r18Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < li7.s1(i9).n4.W2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(li7.s1(i9).n4.W2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                am.D3(i12, r18Var2, null);
                            } else if (o5b.v(i9, true).f.toDouble() < parseDouble) {
                                new bqb(context, ewbVar, hk.j((long) (parseDouble * 1.0E9d), ik.b), new uc((byte) 10));
                            } else {
                                y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                wya.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(l61Var, b1f.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i9 = this.s0;
                viewGroup.addView(frameLayout, b1f.f(-2.0f, -1, 87, i9, 0, i9, 0));
                ye9 ye9Var = this.j1;
                int i10 = this.s0;
                ye9Var.setPadding(i10, 0, i10, am.M(68.0f));
                this.T1.O(false);
                return;
            }
        }
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, false, new cq8(this, (byte) 24), this.H0);
        this.T1 = rhcVar;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131744814, null);
    }

    @Override
    public final boolean R(float f, float f2) {
        qf0 qf0Var = this.O1;
        if (f >= qf0Var.getX() && f <= qf0Var.getX() + qf0Var.getWidth() && f2 >= qf0Var.getY() && f2 <= qf0Var.getY() + qf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    public final void T0() {
        boolean z;
        float f;
        if (this.R1 && !this.I && !this.d) {
            z = true;
        } else {
            z = false;
        }
        if (this.S1 != z) {
            this.S1 = z;
            qf0 qf0Var = this.O1;
            if (qf0Var != null) {
                qf0Var.setEnabled(z);
                qf0Var.setClickable(z);
                ViewPropertyAnimator animate = qf0Var.animate();
                float f2 = 0.6f;
                float f3 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.6f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (z) {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!z) {
                    f3 = 0.0f;
                }
                zr8.s(scaleY, f3, 180L);
            }
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    @Override
    public final void g0() {
        this.R1 = false;
        T0();
    }

    @Override
    public final void i0() {
        this.R1 = true;
        T0();
    }
}
