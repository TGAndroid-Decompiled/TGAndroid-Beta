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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements r28, View.OnClickListener {
    public int H;
    public en I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public jv6 S;
    public ArrayList T;
    public hp5 U;
    public int V;
    public int W;
    public le a;
    public owc b;
    public n7 c;
    public un9 d;
    public nt4 e;
    public xo5 f;
    public nwc h;
    public lwc n;
    public uy4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new jv6();
        this.T = new ArrayList();
        this.N = z;
        this.O = i;
        this.P = arrayList;
        this.y = (byte) 0;
        this.K = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.Ki));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.h6));
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        Object O0;
        int i3;
        float f;
        float f2;
        this.R = false;
        this.Q = false;
        this.T.clear();
        this.S.b();
        this.U = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            frameLayout.a = true;
            frameLayout.b = cn.M(8.0f);
            kp kpVar = new kp(parentActivity, true, true, true);
            frameLayout.c = kpVar;
            int i4 = d7c.u8;
            f8c.U(kpVar, i4, null);
            kpVar.setTextSize(cn.M(18.0f));
            kpVar.setGravity(3);
            kpVar.setTypeface(cn.o());
            kpVar.setPadding(0, cn.M(6.0f), 0, cn.M(12.0f));
            frameLayout.addView(kpVar);
            kp kpVar2 = new kp(parentActivity, true, true, true);
            frameLayout.d = kpVar2;
            kpVar2.setTag(Integer.valueOf(d7c.v8));
            f8c.U(kpVar2, i4, null);
            kpVar2.setTextSize(cn.M(14.0f));
            kpVar2.setGravity(3);
            kpVar2.setPadding(0, 0, cn.M(10.0f), 0);
            frameLayout.addView(kpVar2);
            kpVar.getDrawable().K = true;
            kpVar2.getDrawable().K = true;
            k93 k93Var = k93.f;
            kpVar.b(1.0f, 150L, k93Var);
            kpVar2.b(1.0f, 150L, k93Var);
            frameLayout.setClipChildren(false);
            this.I = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = uo6.a0;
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
            aVar.addView((View) frameLayout, eff.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.N;
        if (b != 0 && b != 2) {
            if (b == 1) {
                k0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(uo6.M0(2131750728, null));
            } else {
                aVar2.setTitle(uo6.M0(2131750652, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 28));
        v8 v8Var = new v8(this, context, (byte) 1);
        this.fragmentView = v8Var;
        le leVar = new le(this, context, (byte) 6);
        this.a = leVar;
        leVar.setVerticalScrollBarEnabled(false);
        cn.y3(this.a, d7c.v0(null, d7c.X5, false));
        v8Var.addView(this.a);
        owc owcVar = new owc(this, context);
        this.b = owcVar;
        this.a.addView(owcVar, eff.c(-2.0f, -1));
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
                        cn.I3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.j0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        f8c.A(this.c, d7c.Gi, null);
        f8c.X(this.c, d7c.A6, null);
        f8c.v(this.c, d7c.Hi, null);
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
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(uo6.M0(2131745330, null));
        this.c.setCustomSelectionActionModeCallback(new le8((byte) 4));
        this.c.setOnKeyListener(new so5(this, (byte) 1));
        this.c.addTextChangedListener(new ms6(this, (byte) 26));
        nt4 nt4Var = new nt4(context, null);
        this.e = nt4Var;
        nt4Var.setViewType(10);
        nt4 nt4Var2 = this.e;
        nt4Var2.x = false;
        nt4Var2.setItemsCount(3);
        nt4 nt4Var3 = this.e;
        int i6 = d7c.A8;
        int i7 = d7c.c6;
        nt4Var3.e(i6, i7, i7);
        v8Var.addView(this.e);
        xo5 xo5Var = new xo5(context, this.e, 1, null, (byte) 2);
        this.f = xo5Var;
        xo5Var.e(h03.r(this.currentAccount).y(), true);
        this.f.d.setText(uo6.M0(2131747792, null));
        v8Var.addView(this.f);
        bi6 bi6Var = new bi6(1, false);
        un9 un9Var = new un9(context, null);
        this.d = un9Var;
        un9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        un9 un9Var2 = this.d;
        nwc nwcVar = new nwc(this, context);
        this.h = nwcVar;
        un9Var2.setAdapter(nwcVar);
        this.d.setLayoutManager(bi6Var);
        this.d.setVerticalScrollBarEnabled(false);
        un9 un9Var3 = this.d;
        if (uo6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        un9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new wm3((byte) 16));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new wbb(this, (byte) 14));
        this.s = uy4.b();
        uy4 uy4Var = new uy4(this.resourceProvider, context, false);
        this.r = uy4Var;
        uy4Var.setImageResource(2131231204);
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
                        cn.I3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.j0();
                        return;
                }
            }
        });
        this.r.setContentDescription(uo6.M0(2131747819, null));
        if (!z2) {
            i5 = 3;
        }
        for (int i8 = 1; i8 <= i5; i8++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i8 == 1) {
                    str = "existing_chats";
                    i3 = 1;
                } else if (i8 == 2 && !this.M) {
                    str = "new_chats";
                    i3 = 2;
                } else {
                    if (i8 == (!this.M ? 1 : 0) + 2) {
                        str = "contacts";
                        i3 = 4;
                    }
                    i3 = 8;
                }
            } else if (z2) {
                if (i8 == 1) {
                    int i9 = cq7.A5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = cq7.A5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = cq7.A5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = cq7.A5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = cq7.A5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = cq7.A5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = cq7.A5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = cq7.A5;
                str = "archived";
                i3 = 128;
            }
            if ((this.O & i3) != 0) {
                hp5 hp5Var = new hp5(this.c.getContext(), str);
                this.b.a(hp5Var, false);
                hp5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Long l = (Long) arrayList.get(i17);
                if (l.longValue() > 0) {
                    O0 = getMessagesController().b2(l);
                } else {
                    O0 = getMessagesController().O0(Long.valueOf(-l.longValue()));
                }
                if (O0 != null) {
                    hp5 hp5Var2 = new hp5(this.c.getContext(), O0);
                    this.b.a(hp5Var2, false);
                    hp5Var2.setOnClickListener(this);
                }
            }
        }
        k0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.N) {
            xo5 xo5Var = this.f;
            if (xo5Var != null) {
                xo5Var.e(false, true);
            }
            nwc nwcVar = this.h;
            if (nwcVar != null) {
                nwcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = cq7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof ip5) {
                            ((ip5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == v28.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f7));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g7));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h7));
        arrayList.add(new h8c(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Gi));
        arrayList.add(new h8c(this.d, 4, new Class[]{ip5.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.Ji));
        arrayList.add(new h8c(this.d, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.c7));
        arrayList.add(new h8c(this.d, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.d7));
        arrayList.add(new h8c(this.d, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.e7));
        arrayList.add(new h8c(this.b, 0, new Class[]{hp5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Li));
        arrayList.add(new h8c(this.b, 0, new Class[]{hp5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Mi));
        return arrayList;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.h0():void");
    }

    public final void i0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.i0(android.content.Context, android.view.View, int):void");
    }

    public final void j0() {
        jv6 jv6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jv6Var.m(); i++) {
            if (jv6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(jv6Var.j(i)));
            }
        }
        lwc lwcVar = this.n;
        if (lwcVar != null) {
            lwcVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void k0() {
        ax2 ax2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                ax2Var = getMessagesController().r4.r1;
            } else {
                ax2Var = getMessagesController().r4.q1;
            }
            int f = ax2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(uo6.a0("MembersCountZero", null, 2131748258, uo6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(uo6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            en enVar = this.I;
            if (i2 == 0) {
                enVar.getTitle().c(uo6.M0(2131745224, null), true, true);
                int i3 = this.W;
                en enVar2 = this.I;
                if (i3 > 0) {
                    enVar2.getSubtitleTextView().c(uo6.M0(2131745223, null), true, true);
                    return;
                } else {
                    enVar2.getSubtitleTextView().c(uo6.M0(2131745221, null), true, true);
                    return;
                }
            }
            kp title = enVar.getTitle();
            int i4 = this.x;
            title.setText(uo6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            en enVar3 = this.I;
            if (i5 > 0) {
                enVar3.getSubtitleTextView().setText(uo6.M0(2131745222, null));
            } else {
                enVar3.getSubtitleTextView().setText(uo6.M0(2131745220, null));
            }
        }
    }

    @Override
    public final void onClick(View view) {
        hp5 hp5Var = (hp5) view;
        if (hp5Var.H) {
            this.U = null;
            this.b.b(hp5Var);
            if (this.y == 2) {
                if (hp5Var.getUid() == -9223372036854775800L) {
                    this.O &= -2;
                } else if (hp5Var.getUid() == -9223372036854775799L) {
                    this.O &= -3;
                } else if (hp5Var.getUid() == Long.MIN_VALUE) {
                    this.O &= -5;
                } else if (hp5Var.getUid() == -9223372036854775807L) {
                    this.O &= -9;
                }
            } else if (hp5Var.getUid() == Long.MIN_VALUE) {
                int i = this.O;
                int i2 = cq7.A5;
                this.O = i & (-2);
            } else if (hp5Var.getUid() == -9223372036854775807L) {
                int i3 = this.O;
                int i4 = cq7.A5;
                this.O = i3 & (-3);
            } else if (hp5Var.getUid() == -9223372036854775806L) {
                int i5 = this.O;
                int i6 = cq7.A5;
                this.O = i5 & (-5);
            } else if (hp5Var.getUid() == -9223372036854775805L) {
                int i7 = this.O;
                int i8 = cq7.A5;
                this.O = i7 & (-9);
            } else if (hp5Var.getUid() == -9223372036854775804L) {
                int i9 = this.O;
                int i10 = cq7.A5;
                this.O = i9 & (-17);
            } else if (hp5Var.getUid() == -9223372036854775803L) {
                int i11 = this.O;
                int i12 = cq7.A5;
                this.O = i11 & (-33);
            } else if (hp5Var.getUid() == -9223372036854775802L) {
                int i13 = this.O;
                int i14 = cq7.A5;
                this.O = i13 & (-65);
            } else if (hp5Var.getUid() == -9223372036854775801L) {
                int i15 = this.O;
                int i16 = cq7.A5;
                this.O = i15 & (-129);
            }
            k0();
            h0();
            return;
        }
        hp5 hp5Var2 = this.U;
        if (hp5Var2 != null) {
            hp5Var2.a();
        }
        this.U = hp5Var;
        hp5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.N);
        v28.f(this.currentAccount).b(this, 2);
        v28.f(this.currentAccount).b(this, v28.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.N);
        v28.f(this.currentAccount).n(this, 2);
        v28.f(this.currentAccount).n(this, v28.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                f8c.l(n7Var, 34, d7c.Gi, null);
                f8c.v(this.c, d7c.Hi, null);
            }
            un9 un9Var = this.d;
            if (un9Var != null) {
                un9Var.F1();
            }
            le leVar = this.a;
            if (leVar != null) {
                cn.y3(leVar, d7c.v0(null, d7c.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof hp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        owc owcVar = this.b;
        if (owcVar != null) {
            owcVar.requestLayout();
        }
    }
}
