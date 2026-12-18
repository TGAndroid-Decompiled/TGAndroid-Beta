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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements r18, View.OnClickListener {
    public int H;
    public em I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public cu6 S;
    public ArrayList T;
    public eo5 U;
    public int V;
    public int W;
    public kd a;
    public kvc b;
    public n7 c;
    public bn9 d;
    public js4 e;
    public un5 f;
    public jvc h;
    public hvc n;
    public sx4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new cu6();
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
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.Ki));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.h6));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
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
        this.R = false;
        this.Q = false;
        this.T.clear();
        this.S.b();
        this.U = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            frameLayout.a = true;
            frameLayout.b = cm.M(8.0f);
            ko koVar = new ko(parentActivity, true, true, true);
            frameLayout.c = koVar;
            int i5 = j6c.u8;
            m7c.U(koVar, i5, null);
            koVar.setTextSize(cm.M(18.0f));
            koVar.setGravity(3);
            koVar.setTypeface(cm.o());
            koVar.setPadding(0, cm.M(6.0f), 0, cm.M(12.0f));
            frameLayout.addView(koVar);
            ko koVar2 = new ko(parentActivity, true, true, true);
            frameLayout.d = koVar2;
            koVar2.setTag(Integer.valueOf(j6c.v8));
            m7c.U(koVar2, i5, null);
            koVar2.setTextSize(cm.M(14.0f));
            koVar2.setGravity(3);
            koVar2.setPadding(0, 0, cm.M(10.0f), 0);
            frameLayout.addView(koVar2);
            koVar.getDrawable().K = true;
            koVar2.getDrawable().K = true;
            i83 i83Var = i83.f;
            koVar.b(1.0f, 150L, i83Var);
            koVar2.b(1.0f, 150L, i83Var);
            frameLayout.setClipChildren(false);
            this.I = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = on6.a0;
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
            aVar.addView((View) frameLayout, zdf.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231248);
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
                aVar2.setTitle(on6.M0(2131750764, null));
            } else {
                aVar2.setTitle(on6.M0(2131750688, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 28));
        v8 v8Var = new v8(this, context, (byte) 1);
        this.fragmentView = v8Var;
        kd kdVar = new kd(this, context, (byte) 6);
        this.a = kdVar;
        kdVar.setVerticalScrollBarEnabled(false);
        cm.x3(this.a, j6c.v0(null, j6c.X5, false));
        v8Var.addView(this.a);
        kvc kvcVar = new kvc(this, context);
        this.b = kvcVar;
        this.a.addView(kvcVar, zdf.c(-2.0f, -1));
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
                        cm.H3(usersSelectActivity.c);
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
        m7c.A(this.c, j6c.Gi, null);
        m7c.X(this.c, j6c.A6, null);
        m7c.v(this.c, j6c.Hi, null);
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
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(on6.M0(2131745372, null));
        this.c.setCustomSelectionActionModeCallback(new xd8((byte) 4));
        this.c.setOnKeyListener(new pn5(this, (byte) 1));
        this.c.addTextChangedListener(new xr6(this, (byte) 25));
        js4 js4Var = new js4(context, null);
        this.e = js4Var;
        js4Var.setViewType(10);
        js4 js4Var2 = this.e;
        js4Var2.x = false;
        js4Var2.setItemsCount(3);
        js4 js4Var3 = this.e;
        int i6 = j6c.A8;
        int i7 = j6c.c6;
        js4Var3.e(i6, i7, i7);
        v8Var.addView(this.e);
        un5 un5Var = new un5(context, this.e, 1, null, (byte) 2);
        this.f = un5Var;
        un5Var.e(gz2.r(this.currentAccount).y(), true);
        this.f.d.setText(on6.M0(2131747833, null));
        v8Var.addView(this.f);
        ug6 ug6Var = new ug6(1, false);
        bn9 bn9Var = new bn9(context, null);
        this.d = bn9Var;
        bn9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        bn9 bn9Var2 = this.d;
        jvc jvcVar = new jvc(this, context);
        this.h = jvcVar;
        bn9Var2.setAdapter(jvcVar);
        this.d.setLayoutManager(ug6Var);
        this.d.setVerticalScrollBarEnabled(false);
        bn9 bn9Var3 = this.d;
        if (on6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        bn9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new bt1((byte) 18));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new kgb(this, (byte) 12));
        this.s = sx4.b();
        sx4 sx4Var = new sx4(this.resourceProvider, context, false);
        this.r = sx4Var;
        sx4Var.setImageResource(2131231203);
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
                        cm.H3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.j0();
                        return;
                }
            }
        });
        this.r.setContentDescription(on6.M0(2131747860, null));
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
                } else if (i8 == 2 && !this.M) {
                    str = "new_chats";
                    i4 = 2;
                } else {
                    if (i8 == (!this.M ? 1 : 0) + 2) {
                        str = "contacts";
                        i4 = 4;
                    }
                    i4 = 8;
                }
            } else if (z2) {
                if (i8 == 1) {
                    int i9 = ep7.z5;
                    i4 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = ep7.z5;
                    i4 = 2;
                } else if (i8 == 3) {
                    int i11 = ep7.z5;
                    str = "groups";
                    i4 = 4;
                } else if (i8 == 4) {
                    int i12 = ep7.z5;
                    str = "channels";
                    i4 = 8;
                } else {
                    int i13 = ep7.z5;
                    str = "bots";
                    i4 = 16;
                }
            } else if (i8 == 1) {
                int i14 = ep7.z5;
                str = "muted";
                i4 = 32;
            } else if (i8 == 2) {
                int i15 = ep7.z5;
                str = "read";
                i4 = 64;
            } else {
                int i16 = ep7.z5;
                str = "archived";
                i4 = 128;
            }
            if ((this.O & i4) != 0) {
                eo5 eo5Var = new eo5(this.c.getContext(), str);
                this.b.a(eo5Var, false);
                eo5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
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
                    eo5 eo5Var2 = new eo5(this.c.getContext(), M0);
                    this.b.a(eo5Var2, false);
                    eo5Var2.setOnClickListener(this);
                }
            }
        }
        k0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.N) {
            un5 un5Var = this.f;
            if (un5Var != null) {
                un5Var.e(false, true);
            }
            jvc jvcVar = this.h;
            if (jvcVar != null) {
                jvcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = ep7.z5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof fo5) {
                            ((fo5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == v18.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Gi));
        arrayList.add(new o7c(this.d, 4, new Class[]{fo5.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.Ji));
        arrayList.add(new o7c(this.d, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.c7));
        arrayList.add(new o7c(this.d, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.d7));
        arrayList.add(new o7c(this.d, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.e7));
        arrayList.add(new o7c(this.b, 0, new Class[]{eo5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Li));
        arrayList.add(new o7c(this.b, 0, new Class[]{eo5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Mi));
        return arrayList;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.h0():void");
    }

    public final void i0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.i0(android.content.Context, android.view.View, int):void");
    }

    public final void j0() {
        cu6 cu6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cu6Var.m(); i++) {
            if (cu6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(cu6Var.j(i)));
            }
        }
        hvc hvcVar = this.n;
        if (hvcVar != null) {
            hvcVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void k0() {
        zv2 zv2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                zv2Var = getMessagesController().q4.m1;
            } else {
                zv2Var = getMessagesController().q4.l1;
            }
            int f = zv2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(on6.a0("MembersCountZero", null, 2131748301, on6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(on6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            em emVar = this.I;
            if (i2 == 0) {
                emVar.getTitle().c(on6.M0(2131745266, null), true, true);
                int i3 = this.W;
                em emVar2 = this.I;
                if (i3 > 0) {
                    emVar2.getSubtitleTextView().c(on6.M0(2131745265, null), true, true);
                    return;
                } else {
                    emVar2.getSubtitleTextView().c(on6.M0(2131745263, null), true, true);
                    return;
                }
            }
            ko title = emVar.getTitle();
            int i4 = this.x;
            title.setText(on6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            em emVar3 = this.I;
            if (i5 > 0) {
                emVar3.getSubtitleTextView().setText(on6.M0(2131745264, null));
            } else {
                emVar3.getSubtitleTextView().setText(on6.M0(2131745262, null));
            }
        }
    }

    @Override
    public final void onClick(View view) {
        eo5 eo5Var = (eo5) view;
        if (eo5Var.H) {
            this.U = null;
            this.b.b(eo5Var);
            if (this.y == 2) {
                if (eo5Var.getUid() == -9223372036854775800L) {
                    this.O &= -2;
                } else if (eo5Var.getUid() == -9223372036854775799L) {
                    this.O &= -3;
                } else if (eo5Var.getUid() == Long.MIN_VALUE) {
                    this.O &= -5;
                } else if (eo5Var.getUid() == -9223372036854775807L) {
                    this.O &= -9;
                }
            } else if (eo5Var.getUid() == Long.MIN_VALUE) {
                int i = this.O;
                int i2 = ep7.z5;
                this.O = i & (-2);
            } else if (eo5Var.getUid() == -9223372036854775807L) {
                int i3 = this.O;
                int i4 = ep7.z5;
                this.O = i3 & (-3);
            } else if (eo5Var.getUid() == -9223372036854775806L) {
                int i5 = this.O;
                int i6 = ep7.z5;
                this.O = i5 & (-5);
            } else if (eo5Var.getUid() == -9223372036854775805L) {
                int i7 = this.O;
                int i8 = ep7.z5;
                this.O = i7 & (-9);
            } else if (eo5Var.getUid() == -9223372036854775804L) {
                int i9 = this.O;
                int i10 = ep7.z5;
                this.O = i9 & (-17);
            } else if (eo5Var.getUid() == -9223372036854775803L) {
                int i11 = this.O;
                int i12 = ep7.z5;
                this.O = i11 & (-33);
            } else if (eo5Var.getUid() == -9223372036854775802L) {
                int i13 = this.O;
                int i14 = ep7.z5;
                this.O = i13 & (-65);
            } else if (eo5Var.getUid() == -9223372036854775801L) {
                int i15 = this.O;
                int i16 = ep7.z5;
                this.O = i15 & (-129);
            }
            k0();
            h0();
            return;
        }
        eo5 eo5Var2 = this.U;
        if (eo5Var2 != null) {
            eo5Var2.a();
        }
        this.U = eo5Var;
        eo5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.N);
        v18.f(this.currentAccount).b(this, 2);
        v18.f(this.currentAccount).b(this, v18.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.N);
        v18.f(this.currentAccount).n(this, 2);
        v18.f(this.currentAccount).n(this, v18.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        cm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                m7c.l(n7Var, 34, j6c.Gi, null);
                m7c.v(this.c, j6c.Hi, null);
            }
            bn9 bn9Var = this.d;
            if (bn9Var != null) {
                bn9Var.E1();
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                cm.x3(kdVar, j6c.v0(null, j6c.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof eo5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        kvc kvcVar = this.b;
        if (kvcVar != null) {
            kvcVar.requestLayout();
        }
    }
}
