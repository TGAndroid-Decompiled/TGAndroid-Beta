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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements zu7, View.OnClickListener {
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
    public wn6 P;
    public ArrayList Q;
    public mi5 R;
    public int S;
    public int T;
    public jd a;
    public skc b;
    public n7 c;
    public hf9 d;
    public bo4 e;
    public bi5 f;
    public rkc h;
    public pkc n;
    public it4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new wn6();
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
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.Qi));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.n6));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    public final void b0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.b0(android.content.Context, android.view.View, int):void");
    }

    public final void c0() {
        wn6 wn6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < wn6Var.m(); i++) {
            if (wn6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(wn6Var.j(i)));
            }
        }
        pkc pkcVar = this.n;
        if (pkcVar != null) {
            pkcVar.d(this.L, arrayList);
        }
        finishFragment();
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
            io ioVar = new io(parentActivity, true, true, true);
            frameLayout.c = ioVar;
            int i4 = nwb.A8;
            lxb.U(ioVar, i4, null);
            ioVar.setTextSize(bm.M(18.0f));
            ioVar.setGravity(3);
            ioVar.setTypeface(bm.o());
            ioVar.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
            frameLayout.addView(ioVar);
            io ioVar2 = new io(parentActivity, true, true, true);
            frameLayout.d = ioVar2;
            ioVar2.setTag(Integer.valueOf(nwb.B8));
            lxb.U(ioVar2, i4, null);
            ioVar2.setTextSize(bm.M(14.0f));
            ioVar2.setGravity(3);
            ioVar2.setPadding(0, 0, bm.M(10.0f), 0);
            frameLayout.addView(ioVar2);
            ioVar.getDrawable().K = true;
            ioVar2.getDrawable().K = true;
            t63 t63Var = t63.f;
            ioVar.b(1.0f, 150L, t63Var);
            ioVar2.b(1.0f, 150L, t63Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = kh6.a0;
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
            aVar.addView((View) frameLayout, k1f.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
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
                aVar2.setTitle(kh6.M0(2131750763, null));
            } else {
                aVar2.setTitle(kh6.M0(2131750687, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 26));
        u8 u8Var = new u8(this, context, (byte) 2);
        this.fragmentView = u8Var;
        jd jdVar = new jd(this, context, (byte) 6);
        this.a = jdVar;
        jdVar.setVerticalScrollBarEnabled(false);
        bm.x3(this.a, nwb.x0(null, nwb.d6, false));
        u8Var.addView(this.a);
        skc skcVar = new skc(this, context);
        this.b = skcVar;
        this.a.addView(skcVar, k1f.c(-2.0f, -1));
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
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        lxb.A(this.c, nwb.Mi, null);
        lxb.X(this.c, nwb.G6, null);
        lxb.v(this.c, nwb.Ni, null);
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
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(kh6.M0(2131745432, null));
        this.c.setCustomSelectionActionModeCallback(new m68((byte) 4));
        this.c.setOnKeyListener(new wh5(this, (byte) 1));
        this.c.addTextChangedListener(new sl6(this, (byte) 25));
        bo4 bo4Var = new bo4(context, null);
        this.e = bo4Var;
        bo4Var.setViewType(10);
        bo4 bo4Var2 = this.e;
        bo4Var2.x = false;
        bo4Var2.setItemsCount(3);
        bo4 bo4Var3 = this.e;
        int i6 = nwb.G8;
        int i7 = nwb.i6;
        bo4Var3.e(i6, i7, i7);
        u8Var.addView(this.e);
        bi5 bi5Var = new bi5(context, this.e, 1, null, (byte) 2);
        this.f = bi5Var;
        bi5Var.e(sx2.r(this.currentAccount).y(), true);
        this.f.d.setText(kh6.M0(2131747893, null));
        u8Var.addView(this.f);
        ra6 ra6Var = new ra6(1, false);
        hf9 hf9Var = new hf9(context, null);
        this.d = hf9Var;
        hf9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        hf9 hf9Var2 = this.d;
        rkc rkcVar = new rkc(this, context);
        this.h = rkcVar;
        hf9Var2.setAdapter(rkcVar);
        this.d.setLayoutManager(ra6Var);
        this.d.setVerticalScrollBarEnabled(false);
        hf9 hf9Var3 = this.d;
        if (kh6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        hf9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new ms1((byte) 17));
        u8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new c7b(this, (byte) 11));
        this.s = it4.b();
        it4 it4Var = new it4(this.resourceProvider, context, false);
        this.r = it4Var;
        it4Var.setImageResource(2131231201);
        u8Var.addView(this.r, this.s);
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
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        this.r.setContentDescription(kh6.M0(2131747920, null));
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
                    int i9 = xi7.w5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = xi7.w5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = xi7.w5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = xi7.w5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = xi7.w5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = xi7.w5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = xi7.w5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = xi7.w5;
                str = "archived";
                i3 = 128;
            }
            if ((this.L & i3) != 0) {
                mi5 mi5Var = new mi5(this.c.getContext(), str);
                this.b.a(mi5Var, false);
                mi5Var.setOnClickListener(this);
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
                    mi5 mi5Var2 = new mi5(this.c.getContext(), M0);
                    this.b.a(mi5Var2, false);
                    mi5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        hu2 hu2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                hu2Var = getMessagesController().n4.n1;
            } else {
                hu2Var = getMessagesController().n4.m1;
            }
            int f = hu2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(kh6.a0("MembersCountZero", null, 2131748354, kh6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(kh6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            dm dmVar = this.F;
            if (i2 == 0) {
                dmVar.getTitle().c(kh6.M0(2131745332, null), true, true);
                int i3 = this.T;
                dm dmVar2 = this.F;
                if (i3 > 0) {
                    dmVar2.getSubtitleTextView().c(kh6.M0(2131745331, null), true, true);
                    return;
                } else {
                    dmVar2.getSubtitleTextView().c(kh6.M0(2131745329, null), true, true);
                    return;
                }
            }
            io title = dmVar.getTitle();
            int i4 = this.x;
            title.setText(kh6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            dm dmVar3 = this.F;
            if (i5 > 0) {
                dmVar3.getSubtitleTextView().setText(kh6.M0(2131745330, null));
            } else {
                dmVar3.getSubtitleTextView().setText(kh6.M0(2131745328, null));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.N) {
            bi5 bi5Var = this.f;
            if (bi5Var != null) {
                bi5Var.e(false, true);
            }
            rkc rkcVar = this.h;
            if (rkcVar != null) {
                rkcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = xi7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof ni5) {
                            ((ni5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == dv7.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l7));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m7));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n7));
        arrayList.add(new nxb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Mi));
        arrayList.add(new nxb(this.d, 4, new Class[]{ni5.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.Pi));
        arrayList.add(new nxb(this.d, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.i7));
        arrayList.add(new nxb(this.d, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.j7));
        arrayList.add(new nxb(this.d, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.k7));
        arrayList.add(new nxb(this.b, 0, new Class[]{mi5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ri));
        arrayList.add(new nxb(this.b, 0, new Class[]{mi5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Si));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        mi5 mi5Var = (mi5) view;
        if (mi5Var.E) {
            this.R = null;
            this.b.b(mi5Var);
            if (this.y == 2) {
                if (mi5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (mi5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (mi5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (mi5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (mi5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = xi7.w5;
                this.L = i & (-2);
            } else if (mi5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = xi7.w5;
                this.L = i3 & (-3);
            } else if (mi5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = xi7.w5;
                this.L = i5 & (-5);
            } else if (mi5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = xi7.w5;
                this.L = i7 & (-9);
            } else if (mi5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = xi7.w5;
                this.L = i9 & (-17);
            } else if (mi5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = xi7.w5;
                this.L = i11 & (-33);
            } else if (mi5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = xi7.w5;
                this.L = i13 & (-65);
            } else if (mi5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = xi7.w5;
                this.L = i15 & (-129);
            }
            d0();
            a0();
            return;
        }
        mi5 mi5Var2 = this.R;
        if (mi5Var2 != null) {
            mi5Var2.a();
        }
        this.R = mi5Var;
        mi5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.N);
        dv7.f(this.currentAccount).b(this, 2);
        dv7.f(this.currentAccount).b(this, dv7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.N);
        dv7.f(this.currentAccount).n(this, 2);
        dv7.f(this.currentAccount).n(this, dv7.T);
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
                lxb.l(n7Var, 34, nwb.Mi, null);
                lxb.v(this.c, nwb.Ni, null);
            }
            hf9 hf9Var = this.d;
            if (hf9Var != null) {
                hf9Var.E1();
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                bm.x3(jdVar, nwb.x0(null, nwb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof mi5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        skc skcVar = this.b;
        if (skcVar != null) {
            skcVar.requestLayout();
        }
    }
}
