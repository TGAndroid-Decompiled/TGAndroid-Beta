package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wic extends e {
    public yx1 H;
    public int I;
    public rp J;
    public long a;
    public long b;
    public long c;
    public f5c d;
    public EditTextBoldCursor e;
    public vic f;
    public yg0[] h;
    public String n;
    public boolean r;
    public sr2 s;
    public ps9 w;
    public TLRPC.TL_forumTopic x;
    public mx4 y;

    public static wic m0(long j, long j2) {
        Bundle i = yz6.i(j, "chat_id");
        i.putLong("topic_id", j2);
        ?? eVar = new e(i);
        eVar.h = new yg0[2];
        eVar.n = "";
        eVar.J = new rp((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        yg0[] yg0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(xo6.M0(2131751139, null));
        } else {
            aVar.setTitle(xo6.M0(2131747882, null));
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new sic(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.y().d(1, xo6.M0(2131751676, null));
        } else {
            aVar2.y().a(2, 2131231251);
        }
        a aVar3 = this.actionBar;
        int i = l8c.U6;
        n9c.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        i6b i6bVar = new i6b(context, null);
        this.fragmentView = i6bVar;
        n9c.h(i, getResourceProvider(), i6bVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        i6bVar.addView(linearLayout);
        xr5 xr5Var = new xr5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            xr5Var.setText(xo6.M0(2131751672, null));
        } else {
            xr5Var.setText(xo6.M0(2131751624, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(xo6.M0(2131751036, null));
        n9c.A(this.e, l8c.Ge, getResourceProvider());
        n9c.X(this.e, l8c.Fe, getResourceProvider());
        this.e.setPadding(cn.M(0.0f), this.e.getPaddingTop(), cn.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, mgf.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new os6(this, (byte) 22));
        uic uicVar = new uic(context, (byte) 0);
        uicVar.setOnClickListener(new View.OnClickListener(this) {
            public final wic b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                f5c f5cVar;
                byte b = r2;
                wic wicVar = this.b;
                switch (b) {
                    case 0:
                        if (wicVar.b == 0 && wicVar.x == null) {
                            mx4 mx4Var = wicVar.y;
                            int i2 = mx4Var.e + 1;
                            mx4Var.e = i2;
                            int[] iArr = mx4.k;
                            if (i2 > 5) {
                                mx4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = mx4Var.h;
                            int i3 = iArr[i2];
                            mx4Var.i = i3;
                            mx4Var.h = (int[]) mx4.l.get(i3);
                            if (l8c.I.o()) {
                                mx4Var.h = new int[]{or2.f(0.2f, mx4Var.h[0], -1), or2.f(0.2f, mx4Var.h[1], -1)};
                            }
                            mx4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new gm(mx4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            wicVar.I = iArr[mx4Var.e];
                            return;
                        }
                        return;
                    default:
                        wicVar.d.setChecked(!f5cVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            yg0 yg0Var = new yg0(context);
            yg0VarArr[i2] = yg0Var;
            uicVar.addView(yg0Var, mgf.e(28, 28, 17));
        }
        frameLayout.addView(uicVar, mgf.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(xr5Var);
        linearLayout2.addView(frameLayout);
        int M = cn.M(16.0f);
        int i3 = l8c.X5;
        Drawable b0 = l8c.b0(M, getThemedColor(i3));
        j9c M2 = n9c.M(i3);
        h8c resourceProvider = getResourceProvider();
        linearLayout2.setBackground(b0);
        n9c.j(linearLayout2, b0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, mgf.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView l = rl4.l(context, 2131232159);
            n9c.s(l, l8c.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            uicVar.addView(l, mgf.e(22, 22, 17));
            frameLayout2.addView(new View(context), mgf.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable b02 = l8c.b0(cn.M(16.0f), getThemedColor(i3));
            j9c M3 = n9c.M(i3);
            h8c resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(b02);
            n9c.j(frameLayout3, b02, M3, null, resourceProvider2);
            f5c f5cVar = new f5c(context);
            this.d = f5cVar;
            f5cVar.getCheckBox().setDrawIconType(0);
            this.d.d(xo6.M0(2131751138, null), !this.x.hidden, false, false);
            f5c f5cVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = l8c.c6;
            n9c.R(f5cVar2, l8c.X(themedColor, getThemedColor(i4), 16, 16), n9c.M(i3), n9c.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final wic b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    f5c f5cVar3;
                    byte b = r2;
                    wic wicVar = this.b;
                    switch (b) {
                        case 0:
                            if (wicVar.b == 0 && wicVar.x == null) {
                                mx4 mx4Var = wicVar.y;
                                int i22 = mx4Var.e + 1;
                                mx4Var.e = i22;
                                int[] iArr = mx4.k;
                                if (i22 > 5) {
                                    mx4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = mx4Var.h;
                                int i32 = iArr[i22];
                                mx4Var.i = i32;
                                mx4Var.h = (int[]) mx4.l.get(i32);
                                if (l8c.I.o()) {
                                    mx4Var.h = new int[]{or2.f(0.2f, mx4Var.h[0], -1), or2.f(0.2f, mx4Var.h[1], -1)};
                                }
                                mx4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new gm(mx4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                wicVar.I = iArr[mx4Var.e];
                                return;
                            }
                            return;
                        default:
                            wicVar.d.setChecked(!f5cVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, mgf.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, mgf.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            s5c s5cVar = new s5c(context);
            s5cVar.setText(xo6.M0(2131751137, null));
            frameLayout2.addView(s5cVar, mgf.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            vic vicVar = new vic(this, this, getParentActivity());
            this.f = vicVar;
            vicVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, mgf.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            sr2 d = px4.d(this.I, "");
            this.y = (mx4) d.a;
            this.w = new ps9(context);
            sr2 sr2Var = new sr2(d, this.w, 0, 0);
            sr2Var.x = true;
            this.f.setForumIconDrawable(sr2Var);
            this.s = sr2Var;
            ps9 ps9Var = this.w;
            yg0 yg0Var2 = yg0VarArr[0];
            ArrayList arrayList = ps9Var.n;
            if (!arrayList.contains(yg0Var2)) {
                arrayList.add(yg0Var2);
            }
            ps9 ps9Var2 = this.w;
            yg0 yg0Var3 = yg0VarArr[1];
            ArrayList arrayList2 = ps9Var2.n;
            if (!arrayList2.contains(yg0Var3)) {
                arrayList2.add(yg0Var3);
            }
            yg0VarArr[0].setImageDrawable(this.s);
            cn.X3(yg0VarArr[0], true, 1.0f, true, false);
            cn.X3(yg0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(yg0VarArr[0]);
            this.y.d.add(yg0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, mgf.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            n0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            n0(0L, true);
        }
        return this.fragmentView;
    }

    public final void n0(Long l, boolean z) {
        long longValue;
        yg0[] yg0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = rn.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        d61.b0(this).r(e, cn.W2(xo6.M0(2131743310, null)), xo6.M0(2131746596, null), new ric(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    rn rnVar = new rn(10, this.currentAccount, longValue);
                    rnVar.setColorFilter(l8c.p3);
                    yg0VarArr[1].setAnimatedEmojiDrawable(rnVar);
                    yg0VarArr[1].setImageDrawable(null);
                } else {
                    xf6 xf6Var = new xf6(1, null);
                    xf6Var.a(this.n);
                    this.w.b(xf6Var, false);
                    yg0VarArr[1].setImageDrawable(this.s);
                    yg0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                yg0 yg0Var = yg0VarArr[0];
                yg0 yg0Var2 = yg0VarArr[1];
                yg0VarArr[0] = yg0Var2;
                yg0VarArr[1] = yg0Var;
                cn.X3(yg0Var2, true, 0.5f, true, true);
                cn.X3(yg0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-this.a, this.c);
            this.x = g;
            if (g == null) {
                return false;
            }
            this.I = g.icon_color;
        } else {
            this.I = mx4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        cn.I3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.J.e();
        vic vicVar = this.f;
        if (vicVar != null) {
            vicVar.setAnimationsEnabled(this.fragmentBeginToShow);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z) {
            this.J.d();
        }
    }
}
