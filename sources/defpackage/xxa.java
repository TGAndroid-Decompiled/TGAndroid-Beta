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
public final class xxa extends mz0 {
    public static final int U1 = 0;
    public final gf0 O1;
    public final LinearLayout P1;
    public final LinearLayout Q1;
    public boolean R1;
    public boolean S1;
    public ahc T1;

    public xxa(final Context context, final int i, final hvb hvbVar, final y0 y0Var) {
        super(1, hvbVar, context, true);
        int i2;
        int i3;
        this.a = i;
        this.q1 = 0.2f;
        this.O0 = true;
        this.P0 = true;
        gf0 gf0Var = new gf0(context, i, xj.b, hvbVar);
        this.O1 = gf0Var;
        gf0Var.setScaleX(0.6f);
        gf0Var.setScaleY(0.6f);
        gf0Var.setAlpha(0.0f);
        this.c.addView(gf0Var, 0, j0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        x6f.a(gf0Var);
        gf0Var.setOnClickListener(new kz(context, hvbVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = kh7.s1(i).o5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231066);
        linearLayout.addView(imageView, j0f.t(80, 80, 1, 0, 0, 0, 8));
        int i4 = lvb.j5;
        TextView b = n8f.b(context, 20.0f, i4, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131744836, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ag6.M0(2131744835, null));
        spannableStringBuilder.setSpan(new qd6(hvbVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, j0f.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = n8f.b(context, 14.0f, i4, false, null);
        io9.p(b2, 17, null, 2131744837);
        linearLayout.addView(b2, j0f.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = n8f.b(context, 14.0f, lvb.L6, true, null);
        b3.setText(ag6.M0(2131744839, null));
        linearLayout2.addView(b3, j0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        rqb rqbVar = new rqb(context, hvbVar);
        linearLayout2.addView(rqbVar, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        rqbVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        rqbVar.addView(tableRow2);
        bu buVar = new bu(context, new int[]{2131231061, 2131231062, 2131231063, 2131231064, 2131231065, 2131231066, 2131231066}, hvbVar, rqbVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) buVar.g(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) buVar.g(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) buVar.g(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) buVar.g(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) buVar.g(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) buVar.g(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) buVar.g(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = n8f.b(context, 14.0f, lvb.y6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        no2 no2Var = new no2(2131231066, 0);
        no2Var.d = false;
        no2Var.I = 0.8f;
        no2Var.J = 0.8f;
        spannableStringBuilder2.setSpan(no2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(pl.K2(ag6.M0(2131744838, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, j0f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, j0f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.Q1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(pl.M(42.0f), pl.M(0.0f), pl.M(42.0f), pl.M(7.0f));
        linearLayout3.setClipToPadding(false);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        final q08 q08Var = new q08(context, hvbVar);
        q08Var.setForceForceUseCenter(true);
        q08Var.setText(ag6.M0(2131744840, null));
        q08Var.setLeftPadding(pl.M(36.0f));
        jwb.X(editTextBoldCursor, lvb.G6, hvbVar);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = pl.M(16.0f);
        editTextBoldCursor.setPadding(pl.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        jwb.C(editTextBoldCursor, lvb.lg, hvbVar);
        jwb.l(editTextBoldCursor, 36, lvb.mg, hvbVar);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setOnFocusChangeListener(new qu0(q08Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(2131231059);
        linearLayout4.addView(imageView2, j0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, j0f.p(-1, -2, 1.0f, 119));
        q08Var.e(editTextBoldCursor);
        q08Var.addView(linearLayout4, j0f.e(-1, -2, 48));
        linearLayout3.addView(q08Var, j0f.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.A6, null);
        q08Var.addView(textView, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(t6b.K0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        bj0.h();
        sb.append(bj0.f("USD", 2, (long) ((j / 1.0E9d) * kh7.s1(i).n4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        final int[] iArr = {2};
        q08Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new wxa(i, editTextBoldCursor, q08Var, iArr, textView));
        r rVar = new r(context, hvbVar, editTextBoldCursor);
        long[] jArr = kh7.s1(i).X3;
        int i5 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i6 = 3;
            if (i5 < (length2 + 2) / 3) {
                LinearLayout i7 = io9.i(context, 0);
                int i8 = 0;
                float f2 = f;
                while (true) {
                    int i9 = i5 * 3;
                    if (i8 < Math.min(i6, jArr.length - i9)) {
                        View view = (View) rVar.a(Long.valueOf(jArr[i9 + i8]));
                        if (i8 == 2) {
                            i3 = 0;
                        } else {
                            i3 = 6;
                        }
                        i7.addView(view, j0f.q(0, 26, 1.0f, 112, 0, 0, i3, 0));
                        i8++;
                        i6 = 3;
                    }
                }
                this.Q1.addView(i7, j0f.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                i5++;
                f = f2;
            } else {
                b61 b61Var = new b61(hvbVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                no2 no2Var2 = new no2(2131231979, 0);
                no2Var2.s = pl.M(f);
                spannableStringBuilder3.setSpan(no2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) ag6.M0(2131744841, null));
                b61Var.i(spannableStringBuilder3, false, true);
                b61Var.setOnClickListener(new View.OnClickListener() {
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
                            int i10 = i;
                            int i11 = (parseDouble > (kh7.s1(i10).n4.Y2.f() / 1.0E9d) ? 1 : (parseDouble == (kh7.s1(i10).n4.Y2.f() / 1.0E9d) ? 0 : -1));
                            q08 q08Var2 = q08Var;
                            int[] iArr2 = iArr;
                            if (i11 > 0) {
                                editTextBoldCursor2.setText(Double.toString(kh7.s1(i10).n4.Y2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i12 = -iArr2[0];
                                iArr2[0] = i12;
                                pl.C3(i12, q08Var2, null);
                            } else if (!TextUtils.isEmpty(text) && parseDouble < kh7.s1(i10).n4.X2.f() / 1.0E9d) {
                                editTextBoldCursor2.setText(Double.toString(kh7.s1(i10).n4.X2.f() / 1.0E9d));
                                editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                                int i13 = -iArr2[0];
                                iArr2[0] = i13;
                                pl.C3(i13, q08Var2, null);
                            } else if (o4b.v(i10, true).f.toDouble() < parseDouble) {
                                new bpb(context, hvbVar, wj.j((long) (parseDouble * 1.0E9d), xj.b), new sc((byte) 10));
                            } else {
                                y0Var.a(Long.valueOf((long) (parseDouble * 1.0E9d)));
                                xxa.this.dismiss();
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(b61Var, j0f.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i10 = this.s0;
                viewGroup.addView(frameLayout, j0f.f(-2.0f, -1, 87, i10, 0, i10, 0));
                td9 td9Var = this.j1;
                int i11 = this.s0;
                td9Var.setPadding(i11, 0, i11, pl.M(68.0f));
                this.T1.O(false);
                return;
            }
        }
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, false, new zo8(this, (byte) 24), this.H0);
        this.T1 = ahcVar;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131744836, null);
    }

    @Override
    public final boolean R(float f, float f2) {
        gf0 gf0Var = this.O1;
        if (f >= gf0Var.getX() && f <= gf0Var.getX() + gf0Var.getWidth() && f2 >= gf0Var.getY() && f2 <= gf0Var.getY() + gf0Var.getHeight()) {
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
            gf0 gf0Var = this.O1;
            if (gf0Var != null) {
                gf0Var.setEnabled(z);
                gf0Var.setClickable(z);
                ViewPropertyAnimator animate = gf0Var.animate();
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
                xq8.s(scaleY, f3, 180L);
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
