package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zb5 extends bf5 {
    public final ec5 n1;

    public zb5(ec5 ec5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = ec5Var;
        int i4 = wtb.Wg;
        int w0 = wtb.w0(null, i4, false);
        uub.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        xe5 xe5Var = new xe5(this, context);
        this.b = xe5Var;
        xe5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (ne2.W(chat)) {
            textView.setText(of6.M0(2131743104, null));
        } else {
            textView.setText(of6.M0(2131742886, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, sye.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(of6.M0(2131742885, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (of6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        foc focVar = new foc(context);
        this.h1 = focVar;
        focVar.setClipChildren(false);
        focVar.setOffscreenPageLimit(4);
        focVar.setClipToPadding(false);
        ol.x3(focVar, 2130706432);
        focVar.setAdapter(new af5(this, (byte) 0));
        focVar.setPageMargin(0);
        this.b.addView(focVar, sye.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        focVar.b(new ye5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, sye.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, sye.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        ze5 ze5Var = new ze5(this, getContext());
        this.i1 = ze5Var;
        ze5Var.setMinWidth(ol.M(64.0f));
        ze5Var.setTag(-1);
        ze5Var.setTextSize(1, 14.0f);
        int i6 = wtb.eh;
        uub.X(ze5Var, i6, null);
        ze5Var.setGravity(17);
        ze5Var.setTypeface(ol.o());
        ze5Var.setText(of6.M0(2131742887, null));
        int M = ol.M(6.0f);
        int o = lo2.o(wtb.w0(null, i6, false), 76);
        ze5Var.setForeground(wtb.i0(M, M, M, M, 0, o, o));
        ze5Var.setPadding(0, ol.M(12.0f), 0, ol.M(12.0f));
        ze5Var.setOnClickListener(new me5(this, (byte) 1));
        this.b.addView(ze5Var, sye.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, sye.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.k1[i7].setTextSize(1, 12.0f);
            this.k1[i7].setTextColor(-1);
            this.k1[i7].setTypeface(ol.o());
            this.k1[i7].setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            this.k1[i7].setGravity(16);
            this.k1[i7].setSingleLine(true);
            this.j1.addView(this.k1[i7], sye.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(of6.M0(2131742890, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(of6.M0(2131742888, null));
            } else {
                textViewArr2[i7].setText(of6.M0(2131742889, null));
            }
            this.k1[i7].setOnClickListener(new w0(this, i7, (byte) 8));
            i7++;
        }
        if (z) {
            this.h1.setCurrentItem(1);
        }
    }

    public final void z0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = wtb.gh;
        pd pdVar = alertDialog$Builder.a;
        pdVar.J = i3;
        dd5 dd5Var = this.n1.b;
        dd5Var.m2 = false;
        pdVar.S = of6.M0(2131742964, null);
        if (i == 0) {
            if (dd5Var.P2.b.rtmp_stream) {
                i2 = 2131742967;
            } else {
                i2 = 2131742965;
            }
            pdVar.U = of6.M0(i2, null);
        } else {
            int i4 = 2131742966;
            if (ne2.W(dd5Var.O2)) {
                if (!dd5Var.P2.b.rtmp_stream) {
                    i4 = 2131743095;
                }
                pdVar.U = of6.M0(i4, null);
            } else {
                if (!dd5Var.P2.b.rtmp_stream) {
                    i4 = 2131742963;
                }
                pdVar.U = of6.M0(i4, null);
            }
        }
        pdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(wtb.U(getContext(), wtb.w0(null, wtb.ei, false), wtb.w0(null, wtb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = wtb.eh;
        uub.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(of6.M0(2131742981, null));
        editTextBoldCursor.setImeOptions(6);
        uub.D(editTextBoldCursor, wtb.fh, null);
        uub.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new wg4(alertDialog$Builder, (byte) 2));
        pdVar.j(wtb.w0(null, wtb.Wg, false));
        pdVar.setOnShowListener(new yb5(this, pdVar, editTextBoldCursor, (byte) 1));
        pdVar.setOnDismissListener(new yg4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(of6.M0(2131744558, null), new jf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(of6.M0(2131752562, null), new vg4(editTextBoldCursor, (byte) 2));
        pdVar.j(wtb.w0(null, wtb.lh, false));
        pdVar.show();
        pdVar.o(wtb.w0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
