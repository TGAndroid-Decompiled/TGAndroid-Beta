package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class x26 extends LinearLayout {
    public final tl5 a;
    public final tub b;
    public final tub c;
    public final fvb d;
    public final fvb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public x26(Context context, TLRPC.Chat chat) {
        super(context);
        boolean z;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        setOrientation(1);
        tl5 tl5Var = new tl5(context, 20);
        this.a = tl5Var;
        tl5Var.setText(fi6.M0(2131752260, null));
        xyb.h(vxb.X5, null, tl5Var);
        addView(tl5Var);
        tub tubVar = new tub(context, 20);
        this.b = tubVar;
        String M0 = fi6.M0(2131752259, null);
        boolean z3 = this.f;
        tubVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        tubVar.setEnabled(z);
        tubVar.setOnClickListener(new View.OnClickListener(this) {
            public final x26 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x26 x26Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = x26Var.f;
                        boolean z5 = !z4;
                        if (x26Var.b(z5, new w26(x26Var, x26Var.h, z4, (byte) 0))) {
                            x26Var.setJoinRequest(false);
                            x26Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = x26Var.h;
                        boolean z7 = !z6;
                        if (x26Var.a(z7, new v26(x26Var, z6, (byte) 0))) {
                            x26Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(tubVar);
        tub tubVar2 = new tub(context, 20);
        this.c = tubVar2;
        tubVar2.f(fi6.M0(2131752264, null), this.h, false);
        tubVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        tubVar2.setEnabled(z2);
        tubVar2.setOnClickListener(new View.OnClickListener(this) {
            public final x26 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x26 x26Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = x26Var.f;
                        boolean z5 = !z4;
                        if (x26Var.b(z5, new w26(x26Var, x26Var.h, z4, (byte) 0))) {
                            x26Var.setJoinRequest(false);
                            x26Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = x26Var.h;
                        boolean z7 = !z6;
                        if (x26Var.a(z7, new v26(x26Var, z6, (byte) 0))) {
                            x26Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(tubVar2);
        fvb fvbVar = new fvb(12, null, context);
        this.d = fvbVar;
        fvbVar.setText(fi6.M0(2131752258, null));
        addView(fvbVar);
        fvb fvbVar2 = new fvb(12, null, context);
        this.e = fvbVar2;
        fvbVar2.setText(fi6.M0(2131752263, null));
        addView(fvbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        tubVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, v26 v26Var);

    public boolean b(boolean z, w26 w26Var) {
        return true;
    }

    public final void c(boolean z) {
        int i;
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.a.setVisibility(i);
        if (z) {
            i2 = 0;
        }
        this.b.setVisibility(i2);
        if (!z) {
            this.f = true;
            this.c.setVisibility(0);
            d(1.0f);
        }
        requestLayout();
    }

    public final void d(float f) {
        int measuredHeight;
        this.s = f;
        tub tubVar = this.c;
        tubVar.setAlpha(f);
        float f2 = 1.0f - f;
        tubVar.setTranslationY((-bm.M(16.0f)) * f2);
        tubVar.setScaleY(1.0f - (0.1f * f2));
        if (tubVar.getMeasuredHeight() <= 0) {
            measuredHeight = bm.M(50.0f);
        } else {
            measuredHeight = tubVar.getMeasuredHeight();
        }
        fvb fvbVar = this.d;
        fvbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        fvbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        fvb fvbVar2 = this.e;
        fvbVar2.setAlpha(f);
        fvbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        fvb fvbVar = this.d;
        float alpha = fvbVar.getAlpha() * fvbVar.getHeight();
        fvb fvbVar2 = this.e;
        return (fvbVar2.getAlpha() * fvbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        tub tubVar = this.b;
        if (tubVar.getVisibility() == 0) {
            int i6 = i3 - i;
            tl5 tl5Var = this.a;
            int measuredHeight = tl5Var.getMeasuredHeight();
            tl5Var.layout(0, 0, i6, measuredHeight);
            i5 = tubVar.getMeasuredHeight() + measuredHeight;
            tubVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        tub tubVar2 = this.c;
        int measuredHeight2 = tubVar2.getMeasuredHeight() + i5;
        tubVar2.layout(0, i5, i7, measuredHeight2);
        fvb fvbVar = this.d;
        fvbVar.layout(0, measuredHeight2, i7, fvbVar.getMeasuredHeight() + measuredHeight2);
        fvb fvbVar2 = this.e;
        fvbVar2.layout(0, measuredHeight2, i7, fvbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        fvb fvbVar;
        fvb fvbVar2;
        float measuredHeight;
        tl5 tl5Var = this.a;
        int i3 = this.w;
        tl5Var.measure(i, i3);
        tub tubVar = this.b;
        tubVar.measure(i, i3);
        tub tubVar2 = this.c;
        tubVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (tubVar.getVisibility() == 0) {
            measuredHeight = (tubVar2.getMeasuredHeight() * this.s) + tubVar.getMeasuredHeight() + tl5Var.getMeasuredHeight();
        } else {
            measuredHeight = tubVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.X1(this.s, fvbVar.getMeasuredHeight(), fvbVar2.getMeasuredHeight())), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = chat;
        boolean z2 = true;
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        this.b.setEnabled(z);
        TLRPC.Chat chat2 = this.n;
        if (!chat2.creator && ((tL_chatAdminRights = chat2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        }
        this.c.setEnabled(z2);
    }

    public void setJoinRequest(boolean z) {
        this.h = z;
        this.c.setChecked(z);
    }

    public void setJoinToSend(boolean z) {
        float f;
        this.f = z;
        tub tubVar = this.b;
        tubVar.setChecked(z);
        tubVar.setDivider(this.f);
        boolean z2 = this.h;
        tub tubVar2 = this.c;
        tubVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.s;
        if (this.f) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(f73.f);
        this.r.addUpdateListener(new kd4(this, (byte) 26));
        this.r.addListener(new nx4(this, (byte) 16));
        tubVar2.setVisibility(0);
        this.r.start();
    }
}
