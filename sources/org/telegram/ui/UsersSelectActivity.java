package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.UsersSelectActivity;
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements as7, View.OnClickListener {
    public int E;
    public rl F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public bm6 P;
    public ArrayList Q;
    public vg5 R;
    public int S;
    public int T;
    public gd a;
    public dic b;
    public l7 c;
    public mc9 d;
    public mn4 e;
    public kg5 f;
    public cic h;
    public aic n;
    public ss4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new bm6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.a0():void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.Si));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final void b0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.b0(android.content.Context, android.view.View, int):void");
    }

    public final void c0() {
        bm6 bm6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bm6Var.m(); i++) {
            if (bm6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(bm6Var.j(i)));
            }
        }
        aic aicVar = this.n;
        if (aicVar != null) {
            aicVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Object M0;
        int i4;
        float f;
        float f2;
        this.O = false;
        this.N = false;
        this.Q.clear();
        this.P.b();
        this.R = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            frameLayout.a = true;
            frameLayout.b = pl.M(8.0f);
            vn vnVar = new vn(parentActivity, true, true, true);
            frameLayout.c = vnVar;
            int i5 = wtb.A8;
            uub.U(vnVar, i5, null);
            vnVar.setTextSize(pl.M(18.0f));
            vnVar.setGravity(3);
            vnVar.setTypeface(pl.o());
            vnVar.setPadding(0, pl.M(6.0f), 0, pl.M(12.0f));
            frameLayout.addView(vnVar);
            vn vnVar2 = new vn(parentActivity, true, true, true);
            frameLayout.d = vnVar2;
            vnVar2.setTag(Integer.valueOf(wtb.B8));
            uub.U(vnVar2, i5, null);
            vnVar2.setTextSize(pl.M(14.0f));
            vnVar2.setGravity(3);
            vnVar2.setPadding(0, 0, pl.M(10.0f), 0);
            frameLayout.addView(vnVar2);
            vnVar.getDrawable().K = true;
            vnVar2.getDrawable().K = true;
            k63 k63Var = k63.f;
            vnVar.b(1.0f, 150L, k63Var);
            vnVar2.b(1.0f, 150L, k63Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = qf6.a0;
            if (z) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            if (z) {
                f2 = 64.0f;
            } else {
                f2 = 0.0f;
            }
            aVar.addView((View) frameLayout, sye.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.K;
        if (b != 0 && b != 2) {
            if (b == 1) {
                d0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(qf6.M0(2131750762, null));
            } else {
                aVar2.setTitle(qf6.M0(2131750686, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 26));
        s8 s8Var = new s8(this, context, (byte) 2);
        this.fragmentView = s8Var;
        gd gdVar = new gd(this, context, (byte) 6);
        this.a = gdVar;
        gdVar.setVerticalScrollBarEnabled(false);
        pl.w3(this.a, wtb.w0(null, wtb.d6, false));
        s8Var.addView(this.a);
        dic dicVar = new dic(this, context);
        this.b = dicVar;
        this.a.addView(dicVar, sye.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b2) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        pl.G3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        uub.A(this.c, wtb.Oi, null);
        uub.X(this.c, wtb.G6, null);
        uub.v(this.c, wtb.Pi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | 176);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        l7 l7Var3 = this.c;
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(qf6.M0(2131745481, null));
        this.c.setCustomSelectionActionModeCallback(new q38((byte) 4));
        this.c.setOnKeyListener(new fg5(this, (byte) 1));
        this.c.addTextChangedListener(new ql6(this, (byte) 23));
        mn4 mn4Var = new mn4(context, null);
        this.e = mn4Var;
        mn4Var.setViewType(10);
        mn4 mn4Var2 = this.e;
        mn4Var2.x = false;
        mn4Var2.setItemsCount(3);
        mn4 mn4Var3 = this.e;
        int i6 = wtb.G8;
        int i7 = wtb.i6;
        mn4Var3.e(i6, i7, i7);
        s8Var.addView(this.e);
        kg5 kg5Var = new kg5(context, this.e, 1, null, (byte) 2);
        this.f = kg5Var;
        kg5Var.e(jx2.r(this.currentAccount).y(), true);
        this.f.d.setText(qf6.M0(2131747941, null));
        s8Var.addView(this.f);
        w86 w86Var = new w86(1, false);
        mc9 mc9Var = new mc9(context, null);
        this.d = mc9Var;
        mc9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        mc9 mc9Var2 = this.d;
        cic cicVar = new cic(this, context);
        this.h = cicVar;
        mc9Var2.setAdapter(cicVar);
        this.d.setLayoutManager(w86Var);
        this.d.setVerticalScrollBarEnabled(false);
        mc9 mc9Var3 = this.d;
        if (qf6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        mc9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new cs1((byte) 16));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new q6b(this, (byte) 9));
        this.s = ss4.b();
        ss4 ss4Var = new ss4(this.resourceProvider, context, false);
        this.r = ss4Var;
        ss4Var.setImageResource(2131231201);
        s8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b2) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        pl.G3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        this.r.setContentDescription(qf6.M0(2131747968, null));
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        for (int i8 = 1; i8 <= i3; i8++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i8 == 1) {
                    str = "existing_chats";
                    i4 = 1;
                } else if (i8 == 2 && !this.J) {
                    str = "new_chats";
                    i4 = 2;
                } else {
                    if (i8 == (!this.J ? 1 : 0) + 2) {
                        str = "contacts";
                        i4 = 4;
                    }
                    i4 = 8;
                }
            } else if (z2) {
                if (i8 == 1) {
                    int i9 = ah7.u5;
                    i4 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = ah7.u5;
                    i4 = 2;
                } else if (i8 == 3) {
                    int i11 = ah7.u5;
                    str = "groups";
                    i4 = 4;
                } else if (i8 == 4) {
                    int i12 = ah7.u5;
                    str = "channels";
                    i4 = 8;
                } else {
                    int i13 = ah7.u5;
                    str = "bots";
                    i4 = 16;
                }
            } else if (i8 == 1) {
                int i14 = ah7.u5;
                str = "muted";
                i4 = 32;
            } else if (i8 == 2) {
                int i15 = ah7.u5;
                str = "read";
                i4 = 64;
            } else {
                int i16 = ah7.u5;
                str = "archived";
                i4 = 128;
            }
            if ((this.L & i4) != 0) {
                vg5 vg5Var = new vg5(this.c.getContext(), str);
                this.b.a(vg5Var, false);
                vg5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Long l = (Long) arrayList.get(i17);
                if (l.longValue() > 0) {
                    M0 = getMessagesController().X1(l);
                } else {
                    M0 = getMessagesController().M0(Long.valueOf(-l.longValue()));
                }
                if (M0 != null) {
                    vg5 vg5Var2 = new vg5(this.c.getContext(), M0);
                    this.b.a(vg5Var2, false);
                    vg5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        yt2 yt2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                yt2Var = getMessagesController().n4.m1;
            } else {
                yt2Var = getMessagesController().n4.l1;
            }
            int f = yt2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(qf6.a0("MembersCountZero", null, 2131748362, qf6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(qf6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            rl rlVar = this.F;
            if (i2 == 0) {
                rlVar.getTitle().c(qf6.M0(2131745381, null), true, true);
                int i3 = this.T;
                rl rlVar2 = this.F;
                if (i3 > 0) {
                    rlVar2.getSubtitleTextView().c(qf6.M0(2131745380, null), true, true);
                    return;
                } else {
                    rlVar2.getSubtitleTextView().c(qf6.M0(2131745378, null), true, true);
                    return;
                }
            }
            vn title = rlVar.getTitle();
            int i4 = this.x;
            title.setText(qf6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            rl rlVar3 = this.F;
            if (i5 > 0) {
                rlVar3.getSubtitleTextView().setText(qf6.M0(2131745379, null));
            } else {
                rlVar3.getSubtitleTextView().setText(qf6.M0(2131745377, null));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.N) {
            kg5 kg5Var = this.f;
            if (kg5Var != null) {
                kg5Var.e(false, true);
            }
            cic cicVar = this.h;
            if (cicVar != null) {
                cicVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = ah7.u5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof wg5) {
                            ((wg5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == es7.R) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oi));
        arrayList.add(new wub(this.d, 4, new Class[]{wg5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
        arrayList.add(new wub(this.d, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(this.d, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.j7));
        arrayList.add(new wub(this.d, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(this.b, 0, new Class[]{vg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ti));
        arrayList.add(new wub(this.b, 0, new Class[]{vg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ui));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        vg5 vg5Var = (vg5) view;
        if (vg5Var.E) {
            this.R = null;
            this.b.b(vg5Var);
            if (this.y == 2) {
                if (vg5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (vg5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (vg5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (vg5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (vg5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = ah7.u5;
                this.L = i & (-2);
            } else if (vg5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = ah7.u5;
                this.L = i3 & (-3);
            } else if (vg5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = ah7.u5;
                this.L = i5 & (-5);
            } else if (vg5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = ah7.u5;
                this.L = i7 & (-9);
            } else if (vg5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = ah7.u5;
                this.L = i9 & (-17);
            } else if (vg5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = ah7.u5;
                this.L = i11 & (-33);
            } else if (vg5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = ah7.u5;
                this.L = i13 & (-65);
            } else if (vg5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = ah7.u5;
                this.L = i15 & (-129);
            }
            d0();
            a0();
            return;
        }
        vg5 vg5Var2 = this.R;
        if (vg5Var2 != null) {
            vg5Var2.a();
        }
        this.R = vg5Var;
        vg5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.N);
        es7.f(this.currentAccount).b(this, 2);
        es7.f(this.currentAccount).b(this, es7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.N);
        es7.f(this.currentAccount).n(this, 2);
        es7.f(this.currentAccount).n(this, es7.R);
    }

    @Override
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        pl.X2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                uub.l(l7Var, 34, wtb.Oi, null);
                uub.v(this.c, wtb.Pi, null);
            }
            mc9 mc9Var = this.d;
            if (mc9Var != null) {
                mc9Var.E1();
            }
            gd gdVar = this.a;
            if (gdVar != null) {
                pl.w3(gdVar, wtb.w0(null, wtb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof vg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        dic dicVar = this.b;
        if (dicVar != null) {
            dicVar.requestLayout();
        }
    }
}
