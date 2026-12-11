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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements nu7, View.OnClickListener {
    public int E;
    public cm F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public vn6 P;
    public ArrayList Q;
    public li5 R;
    public int S;
    public int T;
    public id a;
    public jkc b;
    public n7 c;
    public ye9 d;
    public ao4 e;
    public bi5 f;
    public ikc h;
    public gkc n;
    public gt4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new vn6();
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
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.Qi));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.n6));
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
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
            frameLayout.b = am.M(8.0f);
            io ioVar = new io(parentActivity, true, true, true);
            frameLayout.c = ioVar;
            int i4 = jwb.A8;
            hxb.U(ioVar, i4, null);
            ioVar.setTextSize(am.M(18.0f));
            ioVar.setGravity(3);
            ioVar.setTypeface(am.o());
            ioVar.setPadding(0, am.M(6.0f), 0, am.M(12.0f));
            frameLayout.addView(ioVar);
            io ioVar2 = new io(parentActivity, true, true, true);
            frameLayout.d = ioVar2;
            ioVar2.setTag(Integer.valueOf(jwb.B8));
            hxb.U(ioVar2, i4, null);
            ioVar2.setTextSize(am.M(14.0f));
            ioVar2.setGravity(3);
            ioVar2.setPadding(0, 0, am.M(10.0f), 0);
            frameLayout.addView(ioVar2);
            ioVar.getDrawable().K = true;
            ioVar2.getDrawable().K = true;
            r63 r63Var = r63.f;
            ioVar.b(1.0f, 150L, r63Var);
            ioVar2.b(1.0f, 150L, r63Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = jh6.a0;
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
            aVar.addView((View) frameLayout, b1f.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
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
                aVar2.setTitle(jh6.M0(2131750764, null));
            } else {
                aVar2.setTitle(jh6.M0(2131750688, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 26));
        u8 u8Var = new u8(this, context, (byte) 1);
        this.fragmentView = u8Var;
        id idVar = new id(this, context, (byte) 6);
        this.a = idVar;
        idVar.setVerticalScrollBarEnabled(false);
        am.x3(this.a, jwb.x0(null, jwb.d6, false));
        u8Var.addView(this.a);
        jkc jkcVar = new jkc(this, context);
        this.b = jkcVar;
        this.a.addView(jkcVar, b1f.c(-2.0f, -1));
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
                        am.H3(usersSelectActivity.c);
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
        hxb.A(this.c, jwb.Mi, null);
        hxb.X(this.c, jwb.G6, null);
        hxb.v(this.c, jwb.Ni, null);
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
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(jh6.M0(2131745424, null));
        this.c.setCustomSelectionActionModeCallback(new b68((byte) 4));
        this.c.setOnKeyListener(new wh5(this, (byte) 1));
        this.c.addTextChangedListener(new rl6(this, (byte) 25));
        ao4 ao4Var = new ao4(context, null);
        this.e = ao4Var;
        ao4Var.setViewType(10);
        ao4 ao4Var2 = this.e;
        ao4Var2.x = false;
        ao4Var2.setItemsCount(3);
        ao4 ao4Var3 = this.e;
        int i6 = jwb.G8;
        int i7 = jwb.i6;
        ao4Var3.e(i6, i7, i7);
        u8Var.addView(this.e);
        bi5 bi5Var = new bi5(context, this.e, 1, null, (byte) 2);
        this.f = bi5Var;
        bi5Var.e(px2.r(this.currentAccount).y(), true);
        this.f.d.setText(jh6.M0(2131747885, null));
        u8Var.addView(this.f);
        pa6 pa6Var = new pa6(1, false);
        ye9 ye9Var = new ye9(context, null);
        this.d = ye9Var;
        ye9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ye9 ye9Var2 = this.d;
        ikc ikcVar = new ikc(this, context);
        this.h = ikcVar;
        ye9Var2.setAdapter(ikcVar);
        this.d.setLayoutManager(pa6Var);
        this.d.setVerticalScrollBarEnabled(false);
        ye9 ye9Var3 = this.d;
        if (jh6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ye9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new ks1((byte) 17));
        u8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new y6b(this, (byte) 11));
        this.s = gt4.b();
        gt4 gt4Var = new gt4(this.resourceProvider, context, false);
        this.r = gt4Var;
        gt4Var.setImageResource(2131231201);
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
                        am.H3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.d0();
                        return;
                }
            }
        });
        this.r.setContentDescription(jh6.M0(2131747912, null));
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
                    int i9 = li7.w5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = li7.w5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = li7.w5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = li7.w5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = li7.w5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = li7.w5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = li7.w5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = li7.w5;
                str = "archived";
                i3 = 128;
            }
            if ((this.L & i3) != 0) {
                li5 li5Var = new li5(this.c.getContext(), str);
                this.b.a(li5Var, false);
                li5Var.setOnClickListener(this);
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
                    li5 li5Var2 = new li5(this.c.getContext(), M0);
                    this.b.a(li5Var2, false);
                    li5Var2.setOnClickListener(this);
                }
            }
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        vn6 vn6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < vn6Var.m(); i++) {
            if (vn6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(vn6Var.j(i)));
            }
        }
        gkc gkcVar = this.n;
        if (gkcVar != null) {
            gkcVar.d(this.L, arrayList);
        }
        finishFragment();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.N) {
            bi5 bi5Var = this.f;
            if (bi5Var != null) {
                bi5Var.e(false, true);
            }
            ikc ikcVar = this.h;
            if (ikcVar != null) {
                ikcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = li7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof mi5) {
                            ((mi5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ru7.T) {
            removeSelfFromStack();
        }
    }

    public final void e0() {
        gu2 gu2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                gu2Var = getMessagesController().n4.m1;
            } else {
                gu2Var = getMessagesController().n4.l1;
            }
            int f = gu2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(jh6.a0("MembersCountZero", null, 2131748346, jh6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(jh6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            cm cmVar = this.F;
            if (i2 == 0) {
                cmVar.getTitle().c(jh6.M0(2131745318, null), true, true);
                int i3 = this.T;
                cm cmVar2 = this.F;
                if (i3 > 0) {
                    cmVar2.getSubtitleTextView().c(jh6.M0(2131745317, null), true, true);
                    return;
                } else {
                    cmVar2.getSubtitleTextView().c(jh6.M0(2131745315, null), true, true);
                    return;
                }
            }
            io title = cmVar.getTitle();
            int i4 = this.x;
            title.setText(jh6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            cm cmVar3 = this.F;
            if (i5 > 0) {
                cmVar3.getSubtitleTextView().setText(jh6.M0(2131745316, null));
            } else {
                cmVar3.getSubtitleTextView().setText(jh6.M0(2131745314, null));
            }
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l7));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m7));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n7));
        arrayList.add(new jxb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
        arrayList.add(new jxb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Mi));
        arrayList.add(new jxb(this.d, 4, new Class[]{mi5.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.Pi));
        arrayList.add(new jxb(this.d, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.i7));
        arrayList.add(new jxb(this.d, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.j7));
        arrayList.add(new jxb(this.d, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.k7));
        arrayList.add(new jxb(this.b, 0, new Class[]{li5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ri));
        arrayList.add(new jxb(this.b, 0, new Class[]{li5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Si));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        li5 li5Var = (li5) view;
        if (li5Var.E) {
            this.R = null;
            this.b.b(li5Var);
            if (this.y == 2) {
                if (li5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (li5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (li5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (li5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (li5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = li7.w5;
                this.L = i & (-2);
            } else if (li5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = li7.w5;
                this.L = i3 & (-3);
            } else if (li5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = li7.w5;
                this.L = i5 & (-5);
            } else if (li5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = li7.w5;
                this.L = i7 & (-9);
            } else if (li5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = li7.w5;
                this.L = i9 & (-17);
            } else if (li5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = li7.w5;
                this.L = i11 & (-33);
            } else if (li5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = li7.w5;
                this.L = i13 & (-65);
            } else if (li5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = li7.w5;
                this.L = i15 & (-129);
            }
            e0();
            b0();
            return;
        }
        li5 li5Var2 = this.R;
        if (li5Var2 != null) {
            li5Var2.a();
        }
        this.R = li5Var;
        li5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.N);
        ru7.f(this.currentAccount).b(this, 2);
        ru7.f(this.currentAccount).b(this, ru7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.N);
        ru7.f(this.currentAccount).n(this, 2);
        ru7.f(this.currentAccount).n(this, ru7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        am.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                hxb.l(n7Var, 34, jwb.Mi, null);
                hxb.v(this.c, jwb.Ni, null);
            }
            ye9 ye9Var = this.d;
            if (ye9Var != null) {
                ye9Var.E1();
            }
            id idVar = this.a;
            if (idVar != null) {
                am.x3(idVar, jwb.x0(null, jwb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof li5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        jkc jkcVar = this.b;
        if (jkcVar != null) {
            jkcVar.requestLayout();
        }
    }
}
