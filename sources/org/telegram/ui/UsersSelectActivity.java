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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements kv7, View.OnClickListener {
    public int E;
    public dm F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public ro6 P;
    public ArrayList Q;
    public gj5 R;
    public int S;
    public int T;
    public jd a;
    public cmc b;
    public n7 c;
    public ag9 d;
    public oo4 e;
    public wi5 f;
    public bmc h;
    public zlc n;
    public tt4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new ro6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.Ki));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.h6));
        hashSet.add(Integer.valueOf(vxb.Y6));
        hashSet.add(Integer.valueOf(vxb.Z6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.b0():void");
    }

    public final void c0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.c0(android.content.Context, android.view.View, int):void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        Object M0;
        int i3;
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
            frameLayout.b = bm.M(8.0f);
            jo joVar = new jo(parentActivity, true, true, true);
            frameLayout.c = joVar;
            int i4 = vxb.u8;
            xyb.U(joVar, i4, null);
            joVar.setTextSize(bm.M(18.0f));
            joVar.setGravity(3);
            joVar.setTypeface(bm.o());
            joVar.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
            frameLayout.addView(joVar);
            jo joVar2 = new jo(parentActivity, true, true, true);
            frameLayout.d = joVar2;
            joVar2.setTag(Integer.valueOf(vxb.v8));
            xyb.U(joVar2, i4, null);
            joVar2.setTextSize(bm.M(14.0f));
            joVar2.setGravity(3);
            joVar2.setPadding(0, 0, bm.M(10.0f), 0);
            frameLayout.addView(joVar2);
            joVar.getDrawable().K = true;
            joVar2.getDrawable().K = true;
            f73 f73Var = f73.f;
            joVar.b(1.0f, 150L, f73Var);
            joVar2.b(1.0f, 150L, f73Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = fi6.a0;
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
            aVar.addView((View) frameLayout, x2f.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.K;
        if (b != 0 && b != 2) {
            if (b == 1) {
                e0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(fi6.M0(2131750764, null));
            } else {
                aVar2.setTitle(fi6.M0(2131750688, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 26));
        v8 v8Var = new v8(this, context, (byte) 1);
        this.fragmentView = v8Var;
        jd jdVar = new jd(this, context, (byte) 6);
        this.a = jdVar;
        jdVar.setVerticalScrollBarEnabled(false);
        bm.x3(this.a, vxb.v0(null, vxb.X5, false));
        v8Var.addView(this.a);
        cmc cmcVar = new cmc(this, context);
        this.b = cmcVar;
        this.a.addView(cmcVar, x2f.c(-2.0f, -1));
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
                        bm.H3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.d0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        xyb.A(this.c, vxb.Gi, null);
        xyb.X(this.c, vxb.A6, null);
        xyb.v(this.c, vxb.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | 176);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        n7 n7Var3 = this.c;
        int i5 = 5;
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(fi6.M0(2131745408, null));
        this.c.setCustomSelectionActionModeCallback(new c78((byte) 4));
        this.c.setOnKeyListener(new ri5(this, (byte) 1));
        this.c.addTextChangedListener(new nm6(this, (byte) 25));
        oo4 oo4Var = new oo4(context, null);
        this.e = oo4Var;
        oo4Var.setViewType(10);
        oo4 oo4Var2 = this.e;
        oo4Var2.x = false;
        oo4Var2.setItemsCount(3);
        oo4 oo4Var3 = this.e;
        int i6 = vxb.A8;
        int i7 = vxb.c6;
        oo4Var3.e(i6, i7, i7);
        v8Var.addView(this.e);
        wi5 wi5Var = new wi5(context, this.e, 1, null, (byte) 2);
        this.f = wi5Var;
        wi5Var.e(by2.r(this.currentAccount).y(), true);
        this.f.d.setText(fi6.M0(2131747869, null));
        v8Var.addView(this.f);
        lb6 lb6Var = new lb6(1, false);
        ag9 ag9Var = new ag9(context, null);
        this.d = ag9Var;
        ag9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ag9 ag9Var2 = this.d;
        bmc bmcVar = new bmc(this, context);
        this.h = bmcVar;
        ag9Var2.setAdapter(bmcVar);
        this.d.setLayoutManager(lb6Var);
        this.d.setVerticalScrollBarEnabled(false);
        ag9 ag9Var3 = this.d;
        if (fi6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ag9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new js1((byte) 17));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new k8b(this, (byte) 11));
        this.s = tt4.b();
        tt4 tt4Var = new tt4(this.resourceProvider, context, false);
        this.r = tt4Var;
        tt4Var.setImageResource(2131231201);
        v8Var.addView(this.r, this.s);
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
                        bm.H3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.d0();
                        return;
                }
            }
        });
        this.r.setContentDescription(fi6.M0(2131747896, null));
        if (!z2) {
            i5 = 3;
        }
        for (int i8 = 1; i8 <= i5; i8++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i8 == 1) {
                    str = "existing_chats";
                    i3 = 1;
                } else if (i8 == 2 && !this.J) {
                    str = "new_chats";
                    i3 = 2;
                } else {
                    if (i8 == (!this.J ? 1 : 0) + 2) {
                        str = "contacts";
                        i3 = 4;
                    }
                    i3 = 8;
                }
            } else if (z2) {
                if (i8 == 1) {
                    int i9 = ij7.w5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = ij7.w5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = ij7.w5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = ij7.w5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = ij7.w5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = ij7.w5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = ij7.w5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = ij7.w5;
                str = "archived";
                i3 = 128;
            }
            if ((this.L & i3) != 0) {
                gj5 gj5Var = new gj5(this.c.getContext(), str);
                this.b.a(gj5Var, false);
                gj5Var.setOnClickListener(this);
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
                    gj5 gj5Var2 = new gj5(this.c.getContext(), M0);
                    this.b.a(gj5Var2, false);
                    gj5Var2.setOnClickListener(this);
                }
            }
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        ro6 ro6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ro6Var.m(); i++) {
            if (ro6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(ro6Var.j(i)));
            }
        }
        zlc zlcVar = this.n;
        if (zlcVar != null) {
            zlcVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.N) {
            wi5 wi5Var = this.f;
            if (wi5Var != null) {
                wi5Var.e(false, true);
            }
            bmc bmcVar = this.h;
            if (bmcVar != null) {
                bmcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = ij7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof hj5) {
                            ((hj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ov7.T) {
            removeSelfFromStack();
        }
    }

    public final void e0() {
        su2 su2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                su2Var = getMessagesController().n4.l1;
            } else {
                su2Var = getMessagesController().n4.k1;
            }
            int f = su2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(fi6.a0("MembersCountZero", null, 2131748337, fi6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(fi6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            dm dmVar = this.F;
            if (i2 == 0) {
                dmVar.getTitle().c(fi6.M0(2131745302, null), true, true);
                int i3 = this.T;
                dm dmVar2 = this.F;
                if (i3 > 0) {
                    dmVar2.getSubtitleTextView().c(fi6.M0(2131745301, null), true, true);
                    return;
                } else {
                    dmVar2.getSubtitleTextView().c(fi6.M0(2131745299, null), true, true);
                    return;
                }
            }
            jo title = dmVar.getTitle();
            int i4 = this.x;
            title.setText(fi6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            dm dmVar3 = this.F;
            if (i5 > 0) {
                dmVar3.getSubtitleTextView().setText(fi6.M0(2131745300, null));
            } else {
                dmVar3.getSubtitleTextView().setText(fi6.M0(2131745298, null));
            }
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f7));
        arrayList.add(new zyb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.g7));
        arrayList.add(new zyb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.h7));
        arrayList.add(new zyb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
        arrayList.add(new zyb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b6));
        arrayList.add(new zyb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Gi));
        arrayList.add(new zyb(this.d, 4, new Class[]{hj5.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.Ji));
        arrayList.add(new zyb(this.d, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.c7));
        arrayList.add(new zyb(this.d, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.d7));
        arrayList.add(new zyb(this.d, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.e7));
        arrayList.add(new zyb(this.b, 0, new Class[]{gj5.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Li));
        arrayList.add(new zyb(this.b, 0, new Class[]{gj5.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Mi));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        gj5 gj5Var = (gj5) view;
        if (gj5Var.E) {
            this.R = null;
            this.b.b(gj5Var);
            if (this.y == 2) {
                if (gj5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (gj5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (gj5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (gj5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (gj5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = ij7.w5;
                this.L = i & (-2);
            } else if (gj5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = ij7.w5;
                this.L = i3 & (-3);
            } else if (gj5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = ij7.w5;
                this.L = i5 & (-5);
            } else if (gj5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = ij7.w5;
                this.L = i7 & (-9);
            } else if (gj5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = ij7.w5;
                this.L = i9 & (-17);
            } else if (gj5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = ij7.w5;
                this.L = i11 & (-33);
            } else if (gj5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = ij7.w5;
                this.L = i13 & (-65);
            } else if (gj5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = ij7.w5;
                this.L = i15 & (-129);
            }
            e0();
            b0();
            return;
        }
        gj5 gj5Var2 = this.R;
        if (gj5Var2 != null) {
            gj5Var2.a();
        }
        this.R = gj5Var;
        gj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ov7.f(this.currentAccount).b(this, ov7.N);
        ov7.f(this.currentAccount).b(this, 2);
        ov7.f(this.currentAccount).b(this, ov7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, ov7.N);
        ov7.f(this.currentAccount).n(this, 2);
        ov7.f(this.currentAccount).n(this, ov7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                xyb.l(n7Var, 34, vxb.Gi, null);
                xyb.v(this.c, vxb.Hi, null);
            }
            ag9 ag9Var = this.d;
            if (ag9Var != null) {
                ag9Var.E1();
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                bm.x3(jdVar, vxb.v0(null, vxb.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof gj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        cmc cmcVar = this.b;
        if (cmcVar != null) {
            cmcVar.requestLayout();
        }
    }
}
