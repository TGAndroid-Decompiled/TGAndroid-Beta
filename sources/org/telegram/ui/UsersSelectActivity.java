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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements tw7, View.OnClickListener {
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
    public kp6 P;
    public ArrayList Q;
    public wj5 R;
    public int S;
    public int T;
    public jd a;
    public opc b;
    public n7 c;
    public bi9 d;
    public po4 e;
    public mj5 f;
    public npc h;
    public lpc n;
    public wt4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new kp6();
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
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.Ki));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.h6));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final void b0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.b0(android.content.Context, android.view.View, int):void");
    }

    public final void c0() {
        kp6 kp6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < kp6Var.m(); i++) {
            if (kp6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(kp6Var.j(i)));
            }
        }
        lpc lpcVar = this.n;
        if (lpcVar != null) {
            lpcVar.d(this.L, arrayList);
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
            frameLayout.b = bm.M(8.0f);
            jo joVar = new jo(parentActivity, true, true, true);
            frameLayout.c = joVar;
            int i5 = p0c.u8;
            r1c.U(joVar, i5, null);
            joVar.setTextSize(bm.M(18.0f));
            joVar.setGravity(3);
            joVar.setTypeface(bm.o());
            joVar.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
            frameLayout.addView(joVar);
            jo joVar2 = new jo(parentActivity, true, true, true);
            frameLayout.d = joVar2;
            joVar2.setTag(Integer.valueOf(p0c.v8));
            r1c.U(joVar2, i5, null);
            joVar2.setTextSize(bm.M(14.0f));
            joVar2.setGravity(3);
            joVar2.setPadding(0, 0, bm.M(10.0f), 0);
            frameLayout.addView(joVar2);
            joVar.getDrawable().K = true;
            joVar2.getDrawable().K = true;
            a73 a73Var = a73.f;
            joVar.b(1.0f, 150L, a73Var);
            joVar2.b(1.0f, 150L, a73Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = wi6.a0;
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
            aVar.addView((View) frameLayout, o6f.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231248);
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
                aVar2.setTitle(wi6.M0(2131750761, null));
            } else {
                aVar2.setTitle(wi6.M0(2131750685, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 29));
        v8 v8Var = new v8(this, context, (byte) 1);
        this.fragmentView = v8Var;
        jd jdVar = new jd(this, context, (byte) 6);
        this.a = jdVar;
        jdVar.setVerticalScrollBarEnabled(false);
        bm.y3(this.a, p0c.v0(null, p0c.X5, false));
        v8Var.addView(this.a);
        opc opcVar = new opc(this, context);
        this.b = opcVar;
        this.a.addView(opcVar, o6f.c(-2.0f, -1));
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
                        bm.I3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        r1c.A(this.c, p0c.Gi, null);
        r1c.X(this.c, p0c.A6, null);
        r1c.v(this.c, p0c.Hi, null);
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
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(wi6.M0(2131745358, null));
        this.c.setCustomSelectionActionModeCallback(new z88((byte) 4));
        this.c.setOnKeyListener(new hj5(this, (byte) 1));
        this.c.addTextChangedListener(new fn6(this, (byte) 25));
        po4 po4Var = new po4(context, null);
        this.e = po4Var;
        po4Var.setViewType(10);
        po4 po4Var2 = this.e;
        po4Var2.x = false;
        po4Var2.setItemsCount(3);
        po4 po4Var3 = this.e;
        int i6 = p0c.A8;
        int i7 = p0c.c6;
        po4Var3.e(i6, i7, i7);
        v8Var.addView(this.e);
        mj5 mj5Var = new mj5(context, this.e, 1, null, (byte) 2);
        this.f = mj5Var;
        mj5Var.e(yx2.r(this.currentAccount).y(), true);
        this.f.d.setText(wi6.M0(2131747820, null));
        v8Var.addView(this.f);
        cc6 cc6Var = new cc6(1, false);
        bi9 bi9Var = new bi9(context, null);
        this.d = bi9Var;
        bi9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        bi9 bi9Var2 = this.d;
        npc npcVar = new npc(this, context);
        this.h = npcVar;
        bi9Var2.setAdapter(npcVar);
        this.d.setLayoutManager(cc6Var);
        this.d.setVerticalScrollBarEnabled(false);
        bi9 bi9Var3 = this.d;
        if (wi6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        bi9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new ej3((byte) 16));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 25));
        this.d.setOnScrollListener(new kab(this, (byte) 13));
        this.s = wt4.b();
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.r = wt4Var;
        wt4Var.setImageResource(2131231203);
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
                        bm.I3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        this.r.setContentDescription(wi6.M0(2131747847, null));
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
                    int i9 = pk7.w5;
                    i4 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = pk7.w5;
                    i4 = 2;
                } else if (i8 == 3) {
                    int i11 = pk7.w5;
                    str = "groups";
                    i4 = 4;
                } else if (i8 == 4) {
                    int i12 = pk7.w5;
                    str = "channels";
                    i4 = 8;
                } else {
                    int i13 = pk7.w5;
                    str = "bots";
                    i4 = 16;
                }
            } else if (i8 == 1) {
                int i14 = pk7.w5;
                str = "muted";
                i4 = 32;
            } else if (i8 == 2) {
                int i15 = pk7.w5;
                str = "read";
                i4 = 64;
            } else {
                int i16 = pk7.w5;
                str = "archived";
                i4 = 128;
            }
            if ((this.L & i4) != 0) {
                wj5 wj5Var = new wj5(this.c.getContext(), str);
                this.b.a(wj5Var, false);
                wj5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Long l = (Long) arrayList.get(i17);
                if (l.longValue() > 0) {
                    M0 = getMessagesController().Z1(l);
                } else {
                    M0 = getMessagesController().M0(Long.valueOf(-l.longValue()));
                }
                if (M0 != null) {
                    wj5 wj5Var2 = new wj5(this.c.getContext(), M0);
                    this.b.a(wj5Var2, false);
                    wj5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        qu2 qu2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                qu2Var = getMessagesController().n4.r1;
            } else {
                qu2Var = getMessagesController().n4.q1;
            }
            int f = qu2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(wi6.a0("MembersCountZero", null, 2131748288, wi6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(wi6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            dm dmVar = this.F;
            if (i2 == 0) {
                dmVar.getTitle().c(wi6.M0(2131745252, null), true, true);
                int i3 = this.T;
                dm dmVar2 = this.F;
                if (i3 > 0) {
                    dmVar2.getSubtitleTextView().c(wi6.M0(2131745251, null), true, true);
                    return;
                } else {
                    dmVar2.getSubtitleTextView().c(wi6.M0(2131745249, null), true, true);
                    return;
                }
            }
            jo title = dmVar.getTitle();
            int i4 = this.x;
            title.setText(wi6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            dm dmVar3 = this.F;
            if (i5 > 0) {
                dmVar3.getSubtitleTextView().setText(wi6.M0(2131745250, null));
            } else {
                dmVar3.getSubtitleTextView().setText(wi6.M0(2131745248, null));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.N) {
            mj5 mj5Var = this.f;
            if (mj5Var != null) {
                mj5Var.e(false, true);
            }
            npc npcVar = this.h;
            if (npcVar != null) {
                npcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = pk7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof xj5) {
                            ((xj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == xw7.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Gi));
        arrayList.add(new t1c(this.d, 4, new Class[]{xj5.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.Ji));
        arrayList.add(new t1c(this.d, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.c7));
        arrayList.add(new t1c(this.d, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.d7));
        arrayList.add(new t1c(this.d, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.e7));
        arrayList.add(new t1c(this.b, 0, new Class[]{wj5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Li));
        arrayList.add(new t1c(this.b, 0, new Class[]{wj5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Mi));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        wj5 wj5Var = (wj5) view;
        if (wj5Var.E) {
            this.R = null;
            this.b.b(wj5Var);
            if (this.y == 2) {
                if (wj5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (wj5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (wj5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (wj5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (wj5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = pk7.w5;
                this.L = i & (-2);
            } else if (wj5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = pk7.w5;
                this.L = i3 & (-3);
            } else if (wj5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = pk7.w5;
                this.L = i5 & (-5);
            } else if (wj5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = pk7.w5;
                this.L = i7 & (-9);
            } else if (wj5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = pk7.w5;
                this.L = i9 & (-17);
            } else if (wj5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = pk7.w5;
                this.L = i11 & (-33);
            } else if (wj5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = pk7.w5;
                this.L = i13 & (-65);
            } else if (wj5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = pk7.w5;
                this.L = i15 & (-129);
            }
            d0();
            a0();
            return;
        }
        wj5 wj5Var2 = this.R;
        if (wj5Var2 != null) {
            wj5Var2.a();
        }
        this.R = wj5Var;
        wj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.N);
        xw7.f(this.currentAccount).b(this, 2);
        xw7.f(this.currentAccount).b(this, xw7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.N);
        xw7.f(this.currentAccount).n(this, 2);
        xw7.f(this.currentAccount).n(this, xw7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        bm.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                r1c.l(n7Var, 34, p0c.Gi, null);
                r1c.v(this.c, p0c.Hi, null);
            }
            bi9 bi9Var = this.d;
            if (bi9Var != null) {
                bi9Var.F1();
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                bm.y3(jdVar, p0c.v0(null, p0c.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof wj5) {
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
        opc opcVar = this.b;
        if (opcVar != null) {
            opcVar.requestLayout();
        }
    }
}
