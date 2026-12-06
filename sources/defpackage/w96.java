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
public class w96 extends LinearLayout {
    public boolean E;
    public t96 F;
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
    public v96 r;
    public o8 s;
    public final g91 w;
    public int x;
    public boolean y;

    public w96(Context context, final e eVar, qy0 qy0Var, boolean z, boolean z2) {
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
        textView.setPadding(ul.M(18.0f), ul.M(13.0f), ul.M(40.0f), ul.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(fg6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, n0f.e(40, 48, 21));
        addView(frameLayout, n0f.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        b7f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new ro2(0, context.getDrawable(2131232112)), 0, 1, 0);
        spannableStringBuilder.setSpan(new qh3(ul.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) fg6.M0(2131748670, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(fg6.M0(2131748670, null));
        textView2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setSingleLine(true);
        TextView m = er8.m(linearLayout, textView2, n0f.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        b7f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new ro2(0, context.getDrawable(2131232372)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new qh3(ul.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131748669, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(fg6.M0(2131748669, null));
        m.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(ul.o());
        m.setSingleLine(true);
        TextView m2 = er8.m(linearLayout, m, n0f.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        b7f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new ro2(0, context.getDrawable(2131232118)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new qh3(ul.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) fg6.M0(2131751492, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new qh3(ul.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(ul.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, n0f.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, n0f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        g91 g91Var = new g91(this, context);
        this.w = g91Var;
        ((u96) g91Var.c).setAvatarsTextSize(ul.M(18.0f));
        addView(g91Var, n0f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new j05(this, qy0Var, eVar, (byte) 6));
        if (z) {
            g91Var.setOnClickListener(new q96(this, (byte) 0));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final w96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        w96 w96Var = this.b;
                        try {
                            if (w96Var.b != null) {
                                Context context2 = w96Var.getContext();
                                String str = w96Var.b;
                                eVar2.showDialog(new s96(w96Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = fg6.M0(2131751492, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131751491, null);
                        alertDialog$Builder.j(fg6.M0(2131751556, null), new p96(this.b, (byte) 0));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        eVar2.showDialog(wdVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final w96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        w96 w96Var = this.b;
                        try {
                            if (w96Var.b != null) {
                                Context context2 = w96Var.getContext();
                                String str = w96Var.b;
                                eVar2.showDialog(new s96(w96Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = fg6.M0(2131751492, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        wdVar.U = fg6.M0(2131751491, null);
                        alertDialog$Builder.j(fg6.M0(2131751556, null), new p96(this.b, (byte) 0));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        eVar2.showDialog(wdVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new qg(this, context, qy0Var, eVar, (byte) 11));
        frameLayout.setOnClickListener(new h6(this, (byte) 8));
        f();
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
            d(0, null, false);
        } else if (!TextUtils.equals(this.M, tL_chatInviteExported.link)) {
            d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
            if (tL_chatInviteExported.usage > 0 && tL_chatInviteExported.importers == null && !this.E) {
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                String str = tL_chatInviteExported.link;
                if (str != null) {
                    tL_messages_getChatInviteImporters.flags |= 2;
                    tL_messages_getChatInviteImporters.link = str;
                }
                tL_messages_getChatInviteImporters.peer = qh7.s1(uic.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(uic.t0).sendRequest(tL_messages_getChatInviteImporters, new vy3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        g91 g91Var = this.w;
        if (i == 0) {
            g91Var.setVisibility(8);
            setPadding(ul.M(19.0f), ul.M(18.0f), ul.M(19.0f), ul.M(18.0f));
        } else {
            g91Var.setVisibility(0);
            setPadding(ul.M(19.0f), ul.M(18.0f), ul.M(19.0f), ul.M(10.0f));
            ((TextView) g91Var.b).setText(fg6.G(i, "PeopleJoined", new Object[0]));
            g91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                qh7.s1(uic.t0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((u96) g91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((u96) g91Var.c).b(i3, uic.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((u96) g91Var.c).setCount(0);
        }
        ((u96) g91Var.c).a(z);
    }

    public void e(SpannableStringBuilder spannableStringBuilder) {
        z31 Q = h41.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void f() {
        boolean z = this.L;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        g91 g91Var = this.w;
        if (z) {
            qwb.a0(textView4);
            qwb.a0(textView3);
            qwb.a0(textView2);
            qwb.a0(frameLayout);
            qwb.a0(textView);
            qwb.a0(imageView);
            qwb.a0((TextView) g91Var.b);
            qwb.a0(g91Var);
            t96 t96Var = this.F;
            if (t96Var != null) {
                t96Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = svb.Hi;
        qwb.X(textView4, i, null);
        qwb.X(textView3, i, null);
        qwb.X(textView2, i, null);
        int M = ul.M(21.0f);
        int i2 = svb.Di;
        int x0 = svb.x0(null, i2, false);
        int i3 = svb.Fi;
        int x02 = svb.x0(null, i3, false);
        qwb.R(textView4, svb.i0(M, M, M, M, x0, x02, x02), qwb.M(i2), qwb.M(i3), null);
        int M2 = ul.M(21.0f);
        int x03 = svb.x0(null, i2, false);
        int x04 = svb.x0(null, i3, false);
        qwb.R(textView3, svb.i0(M2, M2, M2, M2, x03, x04, x04), qwb.M(i2), qwb.M(i3), null);
        int M3 = ul.M(21.0f);
        int i4 = svb.ka;
        int x05 = svb.x0(null, i4, false);
        int i5 = svb.d6;
        int o = qo2.o(svb.x0(null, i5, false), 120);
        qwb.R(textView2, svb.i0(M3, M3, M3, M3, x05, o, o), qwb.M(i4), qwb.g(i5, 120), null);
        int M4 = ul.M(21.0f);
        int i6 = svb.e7;
        int x06 = svb.x0(null, i6, false);
        int i7 = svb.i6;
        int o2 = qo2.o(svb.x0(null, i7, false), 76);
        qwb.R(frameLayout, svb.i0(M4, M4, M4, M4, x06, o2, o2), qwb.M(i6), qwb.g(i7, 76), null);
        qwb.X(textView, svb.G6, null);
        qwb.s(imageView, svb.r5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = svb.n6;
        qwb.X((TextView) g91Var.b, i8, null);
        int M5 = ul.M(6.0f);
        int o3 = qo2.o(svb.x0(null, i8, false), 76);
        kg0 i0 = svb.i0(M5, M5, M5, M5, 0, o3, o3);
        mwb g = qwb.g(i8, 76);
        g91Var.setBackground(i0);
        qwb.j(g91Var, i0, null, g, null);
        t96 t96Var2 = this.F;
        if (t96Var2 != null) {
            t96Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(v96 v96Var) {
        this.r = v96Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(fg6.M0(2131748523, null));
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
