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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements jr7, View.OnClickListener {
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
    public gl6 P;
    public ArrayList Q;
    public ag5 R;
    public int S;
    public int T;
    public xc a;
    public fhc b;
    public l7 c;
    public tb9 d;
    public sm4 e;
    public pf5 f;
    public ehc h;
    public chc n;
    public yr4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new gl6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.Z():void");
    }

    public final void a0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.a0(android.content.Context, android.view.View, int):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.Si));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.n6));
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final void b0() {
        gl6 gl6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < gl6Var.m(); i++) {
            if (gl6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(gl6Var.j(i)));
            }
        }
        chc chcVar = this.n;
        if (chcVar != null) {
            chcVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    public final void c0() {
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
                aVar.setSubtitle(ve6.a0("MembersCountZero", null, 2131748365, ve6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(ve6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            il ilVar = this.F;
            if (i2 == 0) {
                ilVar.getTitle().c(ve6.M0(2131745388, null), true, true);
                int i3 = this.T;
                il ilVar2 = this.F;
                if (i3 > 0) {
                    ilVar2.getSubtitleTextView().c(ve6.M0(2131745387, null), true, true);
                    return;
                } else {
                    ilVar2.getSubtitleTextView().c(ve6.M0(2131745385, null), true, true);
                    return;
                }
            }
            hn title = ilVar.getTitle();
            int i4 = this.x;
            title.setText(ve6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            il ilVar3 = this.F;
            if (i5 > 0) {
                ilVar3.getSubtitleTextView().setText(ve6.M0(2131745386, null));
            } else {
                ilVar3.getSubtitleTextView().setText(ve6.M0(2131745384, null));
            }
        }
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
            int i5 = ctb.A8;
            aub.U(hnVar, i5, null);
            hnVar.setTextSize(gl.M(18.0f));
            hnVar.setGravity(3);
            hnVar.setTypeface(gl.o());
            hnVar.setPadding(0, gl.M(6.0f), 0, gl.M(12.0f));
            frameLayout.addView(hnVar);
            hn hnVar2 = new hn(parentActivity, true, true, true);
            frameLayout.d = hnVar2;
            hnVar2.setTag(Integer.valueOf(ctb.B8));
            aub.U(hnVar2, i5, null);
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
            boolean z = ve6.a0;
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
            aVar.addView((View) frameLayout, uxe.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.K;
        if (b != 0 && b != 2) {
            if (b == 1) {
                c0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(ve6.M0(2131750762, null));
            } else {
                aVar2.setTitle(ve6.M0(2131750686, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 26));
        s8 s8Var = new s8(this, context, (byte) 2);
        this.fragmentView = s8Var;
        xc xcVar = new xc(this, context, (byte) 6);
        this.a = xcVar;
        xcVar.setVerticalScrollBarEnabled(false);
        gl.v3(this.a, ctb.w0(null, ctb.d6, false));
        s8Var.addView(this.a);
        fhc fhcVar = new fhc(this, context);
        this.b = fhcVar;
        this.a.addView(fhcVar, uxe.c(-2.0f, -1));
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
                        usersSelectActivity.b0();
                        return;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        aub.A(this.c, ctb.Oi, null);
        aub.X(this.c, ctb.G6, null);
        aub.v(this.c, ctb.Pi, null);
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
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(ve6.M0(2131745488, null));
        this.c.setCustomSelectionActionModeCallback(new z28((byte) 4));
        this.c.setOnKeyListener(new kf5(this, (byte) 1));
        this.c.addTextChangedListener(new vk6(this, (byte) 23));
        sm4 sm4Var = new sm4(context, null);
        this.e = sm4Var;
        sm4Var.setViewType(10);
        sm4 sm4Var2 = this.e;
        sm4Var2.x = false;
        sm4Var2.setItemsCount(3);
        sm4 sm4Var3 = this.e;
        int i6 = ctb.G8;
        int i7 = ctb.i6;
        sm4Var3.e(i6, i7, i7);
        s8Var.addView(this.e);
        pf5 pf5Var = new pf5(context, this.e, 1, null, (byte) 2);
        this.f = pf5Var;
        pf5Var.e(pw2.r(this.currentAccount).y(), true);
        this.f.d.setText(ve6.M0(2131747946, null));
        s8Var.addView(this.f);
        b86 b86Var = new b86(1, false);
        tb9 tb9Var = new tb9(context, null);
        this.d = tb9Var;
        tb9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        tb9 tb9Var2 = this.d;
        ehc ehcVar = new ehc(this, context);
        this.h = ehcVar;
        tb9Var2.setAdapter(ehcVar);
        this.d.setLayoutManager(b86Var);
        this.d.setVerticalScrollBarEnabled(false);
        tb9 tb9Var3 = this.d;
        if (ve6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        tb9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new or1((byte) 16));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new w5b(this, (byte) 9));
        this.s = yr4.b();
        yr4 yr4Var = new yr4(this.resourceProvider, context, false);
        this.r = yr4Var;
        yr4Var.setImageResource(2131231201);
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
                        usersSelectActivity.b0();
                        return;
                }
            }
        });
        this.r.setContentDescription(ve6.M0(2131747973, null));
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
                ag5 ag5Var = new ag5(this.c.getContext(), str);
                this.b.a(ag5Var, false);
                ag5Var.setOnClickListener(this);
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
                    ag5 ag5Var2 = new ag5(this.c.getContext(), M0);
                    this.b.a(ag5Var2, false);
                    ag5Var2.setOnClickListener(this);
                }
            }
        }
        c0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.N) {
            pf5 pf5Var = this.f;
            if (pf5Var != null) {
                pf5Var.e(false, true);
            }
            ehc ehcVar = this.h;
            if (ehcVar != null) {
                ehcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = fg7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof bg5) {
                            ((bg5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == nr7.R) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l7));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.m7));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.n7));
        arrayList.add(new cub(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
        arrayList.add(new cub(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h6));
        arrayList.add(new cub(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Oi));
        arrayList.add(new cub(this.d, 4, new Class[]{bg5.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.Ri));
        arrayList.add(new cub(this.d, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.i7));
        arrayList.add(new cub(this.d, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.j7));
        arrayList.add(new cub(this.d, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.k7));
        arrayList.add(new cub(this.b, 0, new Class[]{ag5.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ti));
        arrayList.add(new cub(this.b, 0, new Class[]{ag5.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ui));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        ag5 ag5Var = (ag5) view;
        if (ag5Var.E) {
            this.R = null;
            this.b.b(ag5Var);
            if (this.y == 2) {
                if (ag5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (ag5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (ag5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (ag5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (ag5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = fg7.s5;
                this.L = i & (-2);
            } else if (ag5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = fg7.s5;
                this.L = i3 & (-3);
            } else if (ag5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = fg7.s5;
                this.L = i5 & (-5);
            } else if (ag5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = fg7.s5;
                this.L = i7 & (-9);
            } else if (ag5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = fg7.s5;
                this.L = i9 & (-17);
            } else if (ag5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = fg7.s5;
                this.L = i11 & (-33);
            } else if (ag5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = fg7.s5;
                this.L = i13 & (-65);
            } else if (ag5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = fg7.s5;
                this.L = i15 & (-129);
            }
            c0();
            Z();
            return;
        }
        ag5 ag5Var2 = this.R;
        if (ag5Var2 != null) {
            ag5Var2.a();
        }
        this.R = ag5Var;
        ag5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.N);
        nr7.f(this.currentAccount).b(this, 2);
        nr7.f(this.currentAccount).b(this, nr7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.N);
        nr7.f(this.currentAccount).n(this, 2);
        nr7.f(this.currentAccount).n(this, nr7.R);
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
                aub.l(l7Var, 34, ctb.Oi, null);
                aub.v(this.c, ctb.Pi, null);
            }
            tb9 tb9Var = this.d;
            if (tb9Var != null) {
                tb9Var.D1();
            }
            xc xcVar = this.a;
            if (xcVar != null) {
                gl.v3(xcVar, ctb.w0(null, ctb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ag5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        fhc fhcVar = this.b;
        if (fhcVar != null) {
            fhcVar.requestLayout();
        }
    }
}
