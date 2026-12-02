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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements kr7, View.OnClickListener {
    public int E;
    public il F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public fl6 P;
    public ArrayList Q;
    public zf5 R;
    public int S;
    public int T;
    public xc a;
    public ihc b;
    public l7 c;
    public ub9 d;
    public rm4 e;
    public of5 f;
    public hhc h;
    public fhc n;
    public xr4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new fl6();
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
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.Si));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.n6));
        hashSet.add(Integer.valueOf(etb.e7));
        hashSet.add(Integer.valueOf(etb.f7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    public final void b0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.b0(android.content.Context, android.view.View, int):void");
    }

    public final void c0() {
        fl6 fl6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fl6Var.m(); i++) {
            if (fl6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(fl6Var.j(i)));
            }
        }
        fhc fhcVar = this.n;
        if (fhcVar != null) {
            fhcVar.a(this.L, arrayList);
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
            frameLayout.b = gl.M(8.0f);
            hn hnVar = new hn(parentActivity, true, true, true);
            frameLayout.c = hnVar;
            int i5 = etb.A8;
            cub.U(hnVar, i5, null);
            hnVar.setTextSize(gl.M(18.0f));
            hnVar.setGravity(3);
            hnVar.setTypeface(gl.o());
            hnVar.setPadding(0, gl.M(6.0f), 0, gl.M(12.0f));
            frameLayout.addView(hnVar);
            hn hnVar2 = new hn(parentActivity, true, true, true);
            frameLayout.d = hnVar2;
            hnVar2.setTag(Integer.valueOf(etb.B8));
            cub.U(hnVar2, i5, null);
            hnVar2.setTextSize(gl.M(14.0f));
            hnVar2.setGravity(3);
            hnVar2.setPadding(0, 0, gl.M(10.0f), 0);
            frameLayout.addView(hnVar2);
            hnVar.getDrawable().K = true;
            hnVar2.getDrawable().K = true;
            q53 q53Var = q53.f;
            hnVar.b(1.0f, 150L, q53Var);
            hnVar2.b(1.0f, 150L, q53Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = ue6.a0;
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
            aVar.addView((View) frameLayout, vxe.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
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
                aVar2.setTitle(ue6.M0(2131750762, null));
            } else {
                aVar2.setTitle(ue6.M0(2131750686, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 26));
        s8 s8Var = new s8(this, context, (byte) 2);
        this.fragmentView = s8Var;
        xc xcVar = new xc(this, context, (byte) 6);
        this.a = xcVar;
        xcVar.setVerticalScrollBarEnabled(false);
        gl.v3(this.a, etb.w0(null, etb.d6, false));
        s8Var.addView(this.a);
        ihc ihcVar = new ihc(this, context);
        this.b = ihcVar;
        this.a.addView(ihcVar, vxe.c(-2.0f, -1));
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
                        gl.F3(usersSelectActivity.c);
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
        cub.A(this.c, etb.Oi, null);
        cub.X(this.c, etb.G6, null);
        cub.v(this.c, etb.Pi, null);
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
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(ue6.M0(2131745483, null));
        this.c.setCustomSelectionActionModeCallback(new a38((byte) 4));
        this.c.setOnKeyListener(new jf5(this, (byte) 1));
        this.c.addTextChangedListener(new uk6(this, (byte) 23));
        rm4 rm4Var = new rm4(context, null);
        this.e = rm4Var;
        rm4Var.setViewType(10);
        rm4 rm4Var2 = this.e;
        rm4Var2.x = false;
        rm4Var2.setItemsCount(3);
        rm4 rm4Var3 = this.e;
        int i6 = etb.G8;
        int i7 = etb.i6;
        rm4Var3.e(i6, i7, i7);
        s8Var.addView(this.e);
        of5 of5Var = new of5(context, this.e, 1, null, (byte) 2);
        this.f = of5Var;
        of5Var.e(pw2.r(this.currentAccount).y(), true);
        this.f.d.setText(ue6.M0(2131747941, null));
        s8Var.addView(this.f);
        a86 a86Var = new a86(1, false);
        ub9 ub9Var = new ub9(context, null);
        this.d = ub9Var;
        ub9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ub9 ub9Var2 = this.d;
        hhc hhcVar = new hhc(this, context);
        this.h = hhcVar;
        ub9Var2.setAdapter(hhcVar);
        this.d.setLayoutManager(a86Var);
        this.d.setVerticalScrollBarEnabled(false);
        ub9 ub9Var3 = this.d;
        if (ue6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ub9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new or1((byte) 16));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new x5b(this, (byte) 9));
        this.s = xr4.b();
        xr4 xr4Var = new xr4(this.resourceProvider, context, false);
        this.r = xr4Var;
        xr4Var.setImageResource(2131231201);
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
                        gl.F3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        this.r.setContentDescription(ue6.M0(2131747968, null));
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
                    int i9 = fg7.s5;
                    i4 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = fg7.s5;
                    i4 = 2;
                } else if (i8 == 3) {
                    int i11 = fg7.s5;
                    str = "groups";
                    i4 = 4;
                } else if (i8 == 4) {
                    int i12 = fg7.s5;
                    str = "channels";
                    i4 = 8;
                } else {
                    int i13 = fg7.s5;
                    str = "bots";
                    i4 = 16;
                }
            } else if (i8 == 1) {
                int i14 = fg7.s5;
                str = "muted";
                i4 = 32;
            } else if (i8 == 2) {
                int i15 = fg7.s5;
                str = "read";
                i4 = 64;
            } else {
                int i16 = fg7.s5;
                str = "archived";
                i4 = 128;
            }
            if ((this.L & i4) != 0) {
                zf5 zf5Var = new zf5(this.c.getContext(), str);
                this.b.a(zf5Var, false);
                zf5Var.setOnClickListener(this);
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
                    zf5 zf5Var2 = new zf5(this.c.getContext(), M0);
                    this.b.a(zf5Var2, false);
                    zf5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        gt2 gt2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                gt2Var = getMessagesController().l4.l1;
            } else {
                gt2Var = getMessagesController().l4.k1;
            }
            int f = gt2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(ue6.a0("MembersCountZero", null, 2131748362, ue6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(ue6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            il ilVar = this.F;
            if (i2 == 0) {
                ilVar.getTitle().c(ue6.M0(2131745383, null), true, true);
                int i3 = this.T;
                il ilVar2 = this.F;
                if (i3 > 0) {
                    ilVar2.getSubtitleTextView().c(ue6.M0(2131745382, null), true, true);
                    return;
                } else {
                    ilVar2.getSubtitleTextView().c(ue6.M0(2131745380, null), true, true);
                    return;
                }
            }
            hn title = ilVar.getTitle();
            int i4 = this.x;
            title.setText(ue6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            il ilVar3 = this.F;
            if (i5 > 0) {
                ilVar3.getSubtitleTextView().setText(ue6.M0(2131745381, null));
            } else {
                ilVar3.getSubtitleTextView().setText(ue6.M0(2131745379, null));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.N) {
            of5 of5Var = this.f;
            if (of5Var != null) {
                of5Var.e(false, true);
            }
            hhc hhcVar = this.h;
            if (hhcVar != null) {
                hhcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = fg7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof ag5) {
                            ((ag5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == or7.R) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l7));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m7));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n7));
        arrayList.add(new eub(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        arrayList.add(new eub(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Oi));
        arrayList.add(new eub(this.d, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.Ri));
        arrayList.add(new eub(this.d, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.i7));
        arrayList.add(new eub(this.d, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.j7));
        arrayList.add(new eub(this.d, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.k7));
        arrayList.add(new eub(this.b, 0, new Class[]{zf5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ti));
        arrayList.add(new eub(this.b, 0, new Class[]{zf5.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ui));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        zf5 zf5Var = (zf5) view;
        if (zf5Var.E) {
            this.R = null;
            this.b.b(zf5Var);
            if (this.y == 2) {
                if (zf5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (zf5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (zf5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (zf5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (zf5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = fg7.s5;
                this.L = i & (-2);
            } else if (zf5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = fg7.s5;
                this.L = i3 & (-3);
            } else if (zf5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = fg7.s5;
                this.L = i5 & (-5);
            } else if (zf5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = fg7.s5;
                this.L = i7 & (-9);
            } else if (zf5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = fg7.s5;
                this.L = i9 & (-17);
            } else if (zf5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = fg7.s5;
                this.L = i11 & (-33);
            } else if (zf5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = fg7.s5;
                this.L = i13 & (-65);
            } else if (zf5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = fg7.s5;
                this.L = i15 & (-129);
            }
            d0();
            a0();
            return;
        }
        zf5 zf5Var2 = this.R;
        if (zf5Var2 != null) {
            zf5Var2.a();
        }
        this.R = zf5Var;
        zf5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.N);
        or7.f(this.currentAccount).b(this, 2);
        or7.f(this.currentAccount).b(this, or7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.N);
        or7.f(this.currentAccount).n(this, 2);
        or7.f(this.currentAccount).n(this, or7.R);
    }

    @Override
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                cub.l(l7Var, 34, etb.Oi, null);
                cub.v(this.c, etb.Pi, null);
            }
            ub9 ub9Var = this.d;
            if (ub9Var != null) {
                ub9Var.D1();
            }
            xc xcVar = this.a;
            if (xcVar != null) {
                gl.v3(xcVar, etb.w0(null, etb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof zf5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        ihc ihcVar = this.b;
        if (ihcVar != null) {
            ihcVar.requestLayout();
        }
    }
}
