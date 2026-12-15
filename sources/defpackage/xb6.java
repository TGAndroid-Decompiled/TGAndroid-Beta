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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public class xb6 extends LinearLayout {
    public boolean E;
    public ub6 F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public final float[] J;
    public String K;
    public boolean L;
    public String M;
    public final TextView a;
    public String b;
    public final e c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final FrameLayout n;
    public wb6 r;
    public o8 s;
    public final p91 w;
    public int x;
    public boolean y;

    public xb6(Context context, final e eVar, vy0 vy0Var, boolean z, boolean z2) {
        super(context);
        this.H = true;
        this.J = new float[2];
        this.c = eVar;
        this.y = z;
        this.I = z2;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(52.0f), bm.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(fi6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setPadding(bm.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, x2f.e(56, -1, 21));
        addView(frameLayout, x2f.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        h9f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new ip2(0, context.getDrawable(2131232114)), 0, 1, 0);
        spannableStringBuilder.setSpan(new hi3(bm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) fi6.M0(2131748644, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(fi6.M0(2131748644, null));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setSingleLine(true);
        TextView m = zs8.m(linearLayout, textView2, x2f.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        h9f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new ip2(0, context.getDrawable(2131232374)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new hi3(bm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) fi6.M0(2131748643, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(fi6.M0(2131748643, null));
        m.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(bm.o());
        m.setSingleLine(true);
        TextView m2 = zs8.m(linearLayout, m, x2f.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        h9f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new ip2(0, context.getDrawable(2131232120)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new hi3(bm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) fi6.M0(2131751493, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new hi3(bm.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(bm.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, x2f.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, x2f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        p91 p91Var = new p91(this, context);
        this.w = p91Var;
        ((vb6) p91Var.c).setAvatarsTextSize(bm.M(18.0f));
        addView(p91Var, x2f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new rx4(this, vy0Var, eVar, (byte) 7));
        if (z) {
            p91Var.setOnClickListener(new pb6(this, (byte) 3));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final xb6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        xb6 xb6Var = this.b;
                        try {
                            if (xb6Var.b != null) {
                                Context context2 = xb6Var.getContext();
                                String str = xb6Var.b;
                                eVar2.showDialog(new tb6(xb6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = fi6.M0(2131751493, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = fi6.M0(2131751492, null);
                        alertDialog$Builder.j(fi6.M0(2131751557, null), new qb6(this.b, (byte) 2));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        eVar2.showDialog(deVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final xb6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        xb6 xb6Var = this.b;
                        try {
                            if (xb6Var.b != null) {
                                Context context2 = xb6Var.getContext();
                                String str = xb6Var.b;
                                eVar2.showDialog(new tb6(xb6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = fi6.M0(2131751493, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = fi6.M0(2131751492, null);
                        alertDialog$Builder.j(fi6.M0(2131751557, null), new qb6(this.b, (byte) 2));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        eVar2.showDialog(deVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new wg(this, vy0Var, eVar, context, (byte) 11));
        frameLayout.setOnClickListener(new h6(this, (byte) 8));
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
        if (this.G != z) {
            this.G = z;
            ImageView imageView = this.d;
            imageView.setVisibility(0);
            imageView.setImageDrawable(imageView.getContext().getDrawable(2131231250));
        }
    }

    public final void c(TLRPC.TL_chatInviteExported tL_chatInviteExported, long j) {
        if (tL_chatInviteExported == null) {
            e(0, null, false);
        } else if (!TextUtils.equals(this.M, tL_chatInviteExported.link)) {
            e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
            if (tL_chatInviteExported.usage > 0 && tL_chatInviteExported.importers == null && !this.E) {
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                String str = tL_chatInviteExported.link;
                if (str != null) {
                    tL_messages_getChatInviteImporters.flags |= 2;
                    tL_messages_getChatInviteImporters.link = str;
                }
                tL_messages_getChatInviteImporters.peer = ij7.s1(wkc.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(wkc.t0).sendRequest(tL_messages_getChatInviteImporters, new lz3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = fi6.M0(2131745662, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131745665, null);
        alertDialog$Builder.j(fi6.M0(2131745663, null), new qb6(this, (byte) 1));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        p91 p91Var = this.w;
        if (i == 0) {
            p91Var.setVisibility(8);
            setPadding(bm.M(19.0f), bm.M(18.0f), bm.M(19.0f), bm.M(18.0f));
        } else {
            p91Var.setVisibility(0);
            setPadding(bm.M(19.0f), bm.M(18.0f), bm.M(19.0f), bm.M(10.0f));
            ((TextView) p91Var.b).setText(fi6.G(i, "PeopleJoined", new Object[0]));
            p91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ij7.s1(wkc.t0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((vb6) p91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((vb6) p91Var.c).b(i3, wkc.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((vb6) p91Var.c).setCount(0);
        }
        ((vb6) p91Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        e41 Q = m41.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        String M0 = fi6.M0(2131748891, null);
        String str2 = this.b;
        String str3 = this.K;
        if (str3 == null) {
            if (this.I) {
                if (z) {
                    i = 2131746149;
                } else {
                    i = 2131746150;
                }
            } else {
                i = 2131746147;
            }
            str3 = fi6.M0(i, null);
        }
        ub6 ub6Var = new ub6(this, context, M0, str2, str3);
        this.F = ub6Var;
        ub6Var.y0();
        this.F.show();
        o8 o8Var = this.s;
        if (o8Var != null) {
            o8Var.d(true);
        }
    }

    public final void h() {
        boolean z = this.L;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        p91 p91Var = this.w;
        if (z) {
            xyb.a0(textView4);
            xyb.a0(textView3);
            xyb.a0(textView2);
            xyb.a0(frameLayout);
            xyb.a0(textView);
            xyb.a0(imageView);
            xyb.a0((TextView) p91Var.b);
            xyb.a0(p91Var);
            ub6 ub6Var = this.F;
            if (ub6Var != null) {
                ub6Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = vxb.Bi;
        xyb.X(textView4, i, null);
        xyb.X(textView3, i, null);
        xyb.X(textView2, i, null);
        int M = bm.M(21.0f);
        int i2 = vxb.xi;
        int v0 = vxb.v0(null, i2, false);
        int i3 = vxb.zi;
        int v02 = vxb.v0(null, i3, false);
        xyb.R(textView4, vxb.g0(M, M, M, M, v0, v02, v02), xyb.M(i2), xyb.M(i3), null);
        int M2 = bm.M(21.0f);
        int v03 = vxb.v0(null, i2, false);
        int v04 = vxb.v0(null, i3, false);
        xyb.R(textView3, vxb.g0(M2, M2, M2, M2, v03, v04, v04), xyb.M(i2), xyb.M(i3), null);
        int M3 = bm.M(21.0f);
        int i4 = vxb.ea;
        int v05 = vxb.v0(null, i4, false);
        int i5 = vxb.X5;
        int o = hp2.o(vxb.v0(null, i5, false), 120);
        xyb.R(textView2, vxb.g0(M3, M3, M3, M3, v05, o, o), xyb.M(i4), xyb.g(i5, 120), null);
        int M4 = bm.M(21.0f);
        int i6 = vxb.Y6;
        int v06 = vxb.v0(null, i6, false);
        int i7 = vxb.c6;
        int o2 = hp2.o(vxb.v0(null, i7, false), 76);
        xyb.R(frameLayout, vxb.g0(M4, M4, M4, M4, v06, o2, o2), xyb.M(i6), xyb.g(i7, 76), null);
        xyb.X(textView, vxb.A6, null);
        xyb.s(imageView, vxb.l5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = vxb.h6;
        xyb.X((TextView) p91Var.b, i8, null);
        int M5 = bm.M(6.0f);
        int o3 = hp2.o(vxb.v0(null, i8, false), 76);
        tv9 g0 = vxb.g0(M5, M5, M5, M5, 0, o3, o3);
        tyb g = xyb.g(i8, 76);
        p91Var.setBackground(g0);
        xyb.j(p91Var, g0, null, g, null);
        ub6 ub6Var2 = this.F;
        if (ub6Var2 != null) {
            ub6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(wb6 wb6Var) {
        this.r = wb6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(fi6.M0(2131748497, null));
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
        this.K = str;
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
