package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public class w86 extends LinearLayout {
    public boolean H;
    public t86 I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public final float[] M;
    public String N;
    public boolean O;
    public String P;
    public final TextView a;
    public String b;
    public final e c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final FrameLayout n;
    public v86 r;
    public o8 s;
    public final b10 w;
    public int x;
    public boolean y;

    public w86(Context context, final e eVar, sy0 sy0Var, boolean z, boolean z2) {
        super(context);
        this.K = true;
        this.M = new float[2];
        this.c = eVar;
        this.y = z;
        this.L = z2;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(pm.M(18.0f), pm.M(13.0f), pm.M(52.0f), pm.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231253));
        imageView.setContentDescription(rf6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setPadding(pm.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, g2i.e(56, -1, 21));
        addView(frameLayout, g2i.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        u8i.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new fn2(0, context.getDrawable(2131232119)), 0, 1, 0);
        spannableStringBuilder.setSpan(new fh3(pm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131748562, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(rf6.M0(2131748562, null));
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setSingleLine(true);
        TextView l = dd8.l(linearLayout, textView2, g2i.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = l;
        u8i.b(l, 0.025f, 1.2f);
        l.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new fn2(0, context.getDrawable(2131232379)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new fh3(pm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131748561, null));
        l.setText(spannableStringBuilder2);
        l.setContentDescription(rf6.M0(2131748561, null));
        l.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        l.setTextSize(1, 14.0f);
        l.setTypeface(pm.o());
        l.setSingleLine(true);
        TextView l2 = dd8.l(linearLayout, l, g2i.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = l2;
        u8i.b(l2, 0.025f, 1.2f);
        l2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new fn2(0, context.getDrawable(2131232125)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new fh3(pm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) rf6.M0(2131751457, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new fh3(pm.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        l2.setText(spannableStringBuilder3);
        l2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        l2.setTextSize(1, 14.0f);
        l2.setTypeface(pm.o());
        l2.setSingleLine(true);
        linearLayout.addView(l2, g2i.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        l2.setVisibility(8);
        addView(linearLayout, g2i.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        b10 b10Var = new b10(this, context);
        this.w = b10Var;
        ((u86) b10Var.c).setAvatarsTextSize(pm.M(18.0f));
        addView(b10Var, g2i.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new v05(this, sy0Var, eVar, (byte) 6));
        if (z) {
            b10Var.setOnClickListener(new p86(this, (byte) 3));
        }
        l.setOnClickListener(new View.OnClickListener(this) {
            public final w86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        w86 w86Var = this.b;
                        try {
                            if (w86Var.b != null) {
                                Context context2 = w86Var.getContext();
                                String str = w86Var.b;
                                eVar2.showDialog(new v(w86Var, context2, str, str, eVar2.getResourceProvider(), (byte) 5));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = rf6.M0(2131751457, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131751456, null);
                        alertDialog$Builder.j(rf6.M0(2131751521, null), new q86(this.b, (byte) 2));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        eVar2.showDialog(bfVar);
                        return;
                }
            }
        });
        l2.setOnClickListener(new View.OnClickListener(this) {
            public final w86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        w86 w86Var = this.b;
                        try {
                            if (w86Var.b != null) {
                                Context context2 = w86Var.getContext();
                                String str = w86Var.b;
                                eVar2.showDialog(new v(w86Var, context2, str, str, eVar2.getResourceProvider(), (byte) 5));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = rf6.M0(2131751457, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131751456, null);
                        alertDialog$Builder.j(rf6.M0(2131751521, null), new q86(this.b, (byte) 2));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        eVar2.showDialog(bfVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new vh(this, sy0Var, eVar, context, (byte) 11));
        frameLayout.setOnClickListener(new i6(this, (byte) 9));
        h();
    }

    public static void a(FrameLayout frameLayout, FrameLayout frameLayout2, float[] fArr) {
        float f = 0.0f;
        float f2 = 0.0f;
        FrameLayout frameLayout3 = frameLayout;
        while (frameLayout3 != frameLayout2) {
            float y = frameLayout3.getY() + f;
            f2 += frameLayout3.getX();
            if (frameLayout3 instanceof ScrollView) {
                y -= frameLayout3.getScrollY();
            }
            f = y;
            if (!(frameLayout3.getParent() instanceof View)) {
                break;
            }
            ?? r3 = (View) frameLayout3.getParent();
            boolean z = r3 instanceof ViewGroup;
            frameLayout3 = r3;
            if (!z) {
                return;
            }
        }
        fArr[0] = f2 - frameLayout2.getPaddingLeft();
        fArr[1] = f - frameLayout2.getPaddingTop();
    }

    public final void b(boolean z) {
        if (this.J != z) {
            this.J = z;
            ImageView imageView = this.d;
            imageView.setVisibility(0);
            imageView.setImageDrawable(imageView.getContext().getDrawable(2131231253));
        }
    }

    public final void c(kxb kxbVar, long j) {
        if (kxbVar == null) {
            e(0, null, false);
        } else if (!TextUtils.equals(this.P, kxbVar.link)) {
            e(kxbVar.usage, kxbVar.importers, false);
            if (kxbVar.usage > 0 && kxbVar.importers == null && !this.H) {
                ?? tLMethod = new TLMethod();
                String str = kxbVar.link;
                if (str != null) {
                    tLMethod.link = str;
                }
                tLMethod.peer = gg7.w1(zhf.w0).n1(-j);
                tLMethod.offset_user = new TLObject();
                tLMethod.limit = Math.min(kxbVar.usage, 3);
                this.H = true;
                ConnectionsManager.getInstance(zhf.w0).sendRequest(tLMethod, new sy3(this, kxbVar, (byte) 16));
            }
        }
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = rf6.M0(2131745551, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131745554, null);
        alertDialog$Builder.j(rf6.M0(2131745552, null), new q86(this, (byte) 1));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        b10 b10Var = this.w;
        if (i == 0) {
            b10Var.setVisibility(8);
            setPadding(pm.M(19.0f), pm.M(18.0f), pm.M(19.0f), pm.M(18.0f));
        } else {
            b10Var.setVisibility(0);
            setPadding(pm.M(19.0f), pm.M(18.0f), pm.M(19.0f), pm.M(10.0f));
            ((TextView) b10Var.b).setText(rf6.G(i, "PeopleJoined", new Object[0]));
            b10Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gg7.w1(zhf.w0).n4((s8d) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((u86) b10Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((u86) b10Var.c).b(i3, zhf.w0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((u86) b10Var.c).setCount(0);
        }
        ((u86) b10Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        c41 Q = j41.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void g() {
        boolean z;
        int i;
        String str = this.b;
        if (str != null && str.endsWith("?direct")) {
            z = true;
        } else {
            z = false;
        }
        Context context = getContext();
        String M0 = rf6.M0(2131748812, null);
        String str2 = this.b;
        String str3 = this.N;
        if (str3 == null) {
            if (this.L) {
                if (z) {
                    i = 2131746038;
                } else {
                    i = 2131746039;
                }
            } else {
                i = 2131746036;
            }
            str3 = rf6.M0(i, null);
        }
        t86 t86Var = new t86(this, context, M0, str2, str3);
        this.I = t86Var;
        t86Var.y0();
        this.I.show();
        o8 o8Var = this.s;
        if (o8Var != null) {
            o8Var.d(true);
        }
    }

    public final void h() {
        boolean z = this.O;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        b10 b10Var = this.w;
        if (z) {
            bwe.a0(textView4);
            bwe.a0(textView3);
            bwe.a0(textView2);
            bwe.a0(frameLayout);
            bwe.a0(textView);
            bwe.a0(imageView);
            bwe.a0((TextView) b10Var.b);
            bwe.a0(b10Var);
            t86 t86Var = this.I;
            if (t86Var != null) {
                t86Var.updateColors();
                return;
            }
            return;
        }
        this.O = true;
        int i = ave.Bi;
        bwe.X(textView4, i, null);
        bwe.X(textView3, i, null);
        bwe.X(textView2, i, null);
        int M = pm.M(21.0f);
        int i2 = ave.xi;
        int v0 = ave.v0(null, i2, false);
        int i3 = ave.zi;
        int v02 = ave.v0(null, i3, false);
        bwe.R(textView4, ave.h0(M, M, M, M, v0, v02, v02), bwe.M(i2), bwe.M(i3), null);
        int M2 = pm.M(21.0f);
        int v03 = ave.v0(null, i2, false);
        int v04 = ave.v0(null, i3, false);
        bwe.R(textView3, ave.h0(M2, M2, M2, M2, v03, v04, v04), bwe.M(i2), bwe.M(i3), null);
        int M3 = pm.M(21.0f);
        int i4 = ave.ea;
        int v05 = ave.v0(null, i4, false);
        int i5 = ave.X5;
        int p = en2.p(ave.v0(null, i5, false), 120);
        bwe.R(textView2, ave.h0(M3, M3, M3, M3, v05, p, p), bwe.M(i4), bwe.g(i5, 120), null);
        int M4 = pm.M(21.0f);
        int i6 = ave.Y6;
        int v06 = ave.v0(null, i6, false);
        int i7 = ave.c6;
        int p2 = en2.p(ave.v0(null, i7, false), 76);
        bwe.R(frameLayout, ave.h0(M4, M4, M4, M4, v06, p2, p2), bwe.M(i6), bwe.g(i7, 76), null);
        bwe.X(textView, ave.A6, null);
        bwe.s(imageView, ave.l5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = ave.h6;
        bwe.X((TextView) b10Var.b, i8, null);
        int M5 = pm.M(6.0f);
        int p3 = en2.p(ave.v0(null, i8, false), 76);
        rq9 h0 = ave.h0(M5, M5, M5, M5, 0, p3, p3);
        xve g = bwe.g(i8, 76);
        b10Var.setBackground(h0);
        bwe.j(b10Var, h0, null, g, null);
        t86 t86Var2 = this.I;
        if (t86Var2 != null) {
            t86Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.K = z;
    }

    public void setDelegate(v86 v86Var) {
        this.r = v86Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(rf6.M0(2131748415, null));
        } else if (str.startsWith("https://")) {
            textView.setText(str.substring(8));
        } else {
            textView.setText(str);
        }
    }

    public void setPermanent(boolean z) {
        this.y = z;
    }

    public void setQrText(String str) {
        this.N = str;
    }

    public void setRevoke(boolean z) {
        TextView textView = this.h;
        TextView textView2 = this.e;
        TextView textView3 = this.f;
        ImageView imageView = this.d;
        if (z) {
            imageView.setVisibility(8);
            textView3.setVisibility(8);
            textView2.setVisibility(8);
            textView.setVisibility(0);
            return;
        }
        imageView.setVisibility(0);
        textView3.setVisibility(0);
        textView2.setVisibility(0);
        textView.setVisibility(8);
    }
}
