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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements ap7, View.OnClickListener {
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
    public ej6 P;
    public ArrayList Q;
    public xd5 R;
    public int S;
    public int T;
    public xc a;
    public tec b;
    public l7 c;
    public l99 d;
    public pl4 e;
    public md5 f;
    public sec h;
    public qec n;
    public wq4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new ej6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    public final void Y() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.Y():void");
    }

    public final void Z(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.Z(android.content.Context, android.view.View, int):void");
    }

    public final void a0() {
        ej6 ej6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ej6Var.m(); i++) {
            if (ej6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(ej6Var.j(i)));
            }
        }
        qec qecVar = this.n;
        if (qecVar != null) {
            qecVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.Si));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.n6));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0() {
        ms2 ms2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                ms2Var = getMessagesController().l4.k1;
            } else {
                ms2Var = getMessagesController().l4.j1;
            }
            int f = ms2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(sc6.a0("MembersCountZero", null, 2131748365, sc6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(sc6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            il ilVar = this.F;
            if (i2 == 0) {
                ilVar.getTitle().c(sc6.M0(2131745388, null), true, true);
                int i3 = this.T;
                il ilVar2 = this.F;
                if (i3 > 0) {
                    ilVar2.getSubtitleTextView().c(sc6.M0(2131745387, null), true, true);
                    return;
                } else {
                    ilVar2.getSubtitleTextView().c(sc6.M0(2131745385, null), true, true);
                    return;
                }
            }
            hn title = ilVar.getTitle();
            int i4 = this.x;
            title.setText(sc6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            il ilVar3 = this.F;
            if (i5 > 0) {
                ilVar3.getSubtitleTextView().setText(sc6.M0(2131745386, null));
            } else {
                ilVar3.getSubtitleTextView().setText(sc6.M0(2131745384, null));
            }
        }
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
            frameLayout.b = gl.M(8.0f);
            hn hnVar = new hn(parentActivity, true, true, true);
            frameLayout.c = hnVar;
            int i4 = pqb.A8;
            nrb.U(hnVar, i4, null);
            hnVar.setTextSize(gl.M(18.0f));
            hnVar.setGravity(3);
            hnVar.setTypeface(gl.o());
            hnVar.setPadding(0, gl.M(6.0f), 0, gl.M(12.0f));
            frameLayout.addView(hnVar);
            hn hnVar2 = new hn(parentActivity, true, true, true);
            frameLayout.d = hnVar2;
            hnVar2.setTag(Integer.valueOf(pqb.B8));
            nrb.U(hnVar2, i4, null);
            hnVar2.setTextSize(gl.M(14.0f));
            hnVar2.setGravity(3);
            hnVar2.setPadding(0, 0, gl.M(10.0f), 0);
            frameLayout.addView(hnVar2);
            hnVar.getDrawable().K = true;
            hnVar2.getDrawable().K = true;
            t43 t43Var = t43.f;
            hnVar.b(1.0f, 150L, t43Var);
            hnVar2.b(1.0f, 150L, t43Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = sc6.a0;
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
            aVar.addView((View) frameLayout, que.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.K;
        if (b != 0 && b != 2) {
            if (b == 1) {
                b0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(sc6.M0(2131750762, null));
            } else {
                aVar2.setTitle(sc6.M0(2131750686, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 27));
        s8 s8Var = new s8(this, context, (byte) 2);
        this.fragmentView = s8Var;
        xc xcVar = new xc(this, context, (byte) 6);
        this.a = xcVar;
        xcVar.setVerticalScrollBarEnabled(false);
        gl.v3(this.a, pqb.w0(null, pqb.d6, false));
        s8Var.addView(this.a);
        tec tecVar = new tec(this, context);
        this.b = tecVar;
        this.a.addView(tecVar, que.c(-2.0f, -1));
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
                        usersSelectActivity.a0();
                        return;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        nrb.A(this.c, pqb.Oi, null);
        nrb.X(this.c, pqb.G6, null);
        nrb.v(this.c, pqb.Pi, null);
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
        int i5 = 5;
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(sc6.M0(2131745488, null));
        this.c.setCustomSelectionActionModeCallback(new p08((byte) 4));
        this.c.setOnKeyListener(new hd5(this, (byte) 1));
        this.c.addTextChangedListener(new si6(this, (byte) 23));
        pl4 pl4Var = new pl4(context, null);
        this.e = pl4Var;
        pl4Var.setViewType(10);
        pl4 pl4Var2 = this.e;
        pl4Var2.x = false;
        pl4Var2.setItemsCount(3);
        pl4 pl4Var3 = this.e;
        int i6 = pqb.G8;
        int i7 = pqb.i6;
        pl4Var3.e(i6, i7, i7);
        s8Var.addView(this.e);
        md5 md5Var = new md5(context, this.e, 1, null, (byte) 2);
        this.f = md5Var;
        md5Var.e(uv2.r(this.currentAccount).y(), true);
        this.f.d.setText(sc6.M0(2131747946, null));
        s8Var.addView(this.f);
        a66 a66Var = new a66(1, false);
        l99 l99Var = new l99(context, null);
        this.d = l99Var;
        l99Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        l99 l99Var2 = this.d;
        sec secVar = new sec(this, context);
        this.h = secVar;
        l99Var2.setAdapter(secVar);
        this.d.setLayoutManager(a66Var);
        this.d.setVerticalScrollBarEnabled(false);
        l99 l99Var3 = this.d;
        if (sc6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        l99Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new dr1((byte) 16));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new v6b(this, (byte) 8));
        this.s = wq4.b();
        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
        this.r = wq4Var;
        wq4Var.setImageResource(2131231201);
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
                        usersSelectActivity.a0();
                        return;
                }
            }
        });
        this.r.setContentDescription(sc6.M0(2131747973, null));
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
                    int i9 = ce7.s5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = ce7.s5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = ce7.s5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = ce7.s5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = ce7.s5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = ce7.s5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = ce7.s5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = ce7.s5;
                str = "archived";
                i3 = 128;
            }
            if ((this.L & i3) != 0) {
                xd5 xd5Var = new xd5(this.c.getContext(), str);
                this.b.a(xd5Var, false);
                xd5Var.setOnClickListener(this);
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
                    xd5 xd5Var2 = new xd5(this.c.getContext(), M0);
                    this.b.a(xd5Var2, false);
                    xd5Var2.setOnClickListener(this);
                }
            }
        }
        b0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.N) {
            md5 md5Var = this.f;
            if (md5Var != null) {
                md5Var.e(false, true);
            }
            sec secVar = this.h;
            if (secVar != null) {
                secVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = ce7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof zd5) {
                            ((zd5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ep7.R) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Oi));
        arrayList.add(new prb(this.d, 4, new Class[]{zd5.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.Ri));
        arrayList.add(new prb(this.d, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.i7));
        arrayList.add(new prb(this.d, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.j7));
        arrayList.add(new prb(this.d, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.k7));
        arrayList.add(new prb(this.b, 0, new Class[]{xd5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ti));
        arrayList.add(new prb(this.b, 0, new Class[]{xd5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ui));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        xd5 xd5Var = (xd5) view;
        if (xd5Var.E) {
            this.R = null;
            this.b.b(xd5Var);
            if (this.y == 2) {
                if (xd5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (xd5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (xd5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (xd5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (xd5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = ce7.s5;
                this.L = i & (-2);
            } else if (xd5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = ce7.s5;
                this.L = i3 & (-3);
            } else if (xd5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = ce7.s5;
                this.L = i5 & (-5);
            } else if (xd5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = ce7.s5;
                this.L = i7 & (-9);
            } else if (xd5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = ce7.s5;
                this.L = i9 & (-17);
            } else if (xd5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = ce7.s5;
                this.L = i11 & (-33);
            } else if (xd5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = ce7.s5;
                this.L = i13 & (-65);
            } else if (xd5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = ce7.s5;
                this.L = i15 & (-129);
            }
            b0();
            Y();
            return;
        }
        xd5 xd5Var2 = this.R;
        if (xd5Var2 != null) {
            xd5Var2.a();
        }
        this.R = xd5Var;
        xd5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.N);
        ep7.f(this.currentAccount).b(this, 2);
        ep7.f(this.currentAccount).b(this, ep7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.N);
        ep7.f(this.currentAccount).n(this, 2);
        ep7.f(this.currentAccount).n(this, ep7.R);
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
                nrb.l(l7Var, 34, pqb.Oi, null);
                nrb.v(this.c, pqb.Pi, null);
            }
            l99 l99Var = this.d;
            if (l99Var != null) {
                l99Var.A1();
            }
            xc xcVar = this.a;
            if (xcVar != null) {
                gl.v3(xcVar, pqb.w0(null, pqb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof xd5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        tec tecVar = this.b;
        if (tecVar != null) {
            tecVar.requestLayout();
        }
    }
}
