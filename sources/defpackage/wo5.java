package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class wo5 implements View.OnKeyListener {
    public final byte a;
    public boolean b;
    public final e c;

    public wo5(e eVar, byte b) {
        this.a = b;
        this.c = eVar;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        e eVar = this.c;
        boolean z = true;
        switch (b) {
            case 0:
                ep5 ep5Var = (ep5) eVar;
                if (i == 67) {
                    if (keyEvent.getAction() == 0) {
                        if (ep5Var.f.r.length() != 0) {
                            z = false;
                        }
                        this.b = z;
                    } else if (keyEvent.getAction() == 1 && this.b && !ep5Var.e0.isEmpty()) {
                        ep5Var.h.c((lp5) y50.g(1, ep5Var.e0));
                        ep5Var.F0();
                        ep5Var.t0();
                        return true;
                    }
                }
                return false;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                ArrayList arrayList = usersSelectActivity.T;
                if (i == 67) {
                    if (keyEvent.getAction() == 0) {
                        if (usersSelectActivity.c.length() != 0) {
                            z = false;
                        }
                        this.b = z;
                    } else if (keyEvent.getAction() == 1 && this.b && !arrayList.isEmpty()) {
                        lp5 lp5Var = (lp5) y50.g(1, arrayList);
                        usersSelectActivity.b.b(lp5Var);
                        if (usersSelectActivity.y == 2) {
                            if (lp5Var.getUid() == -9223372036854775800L) {
                                usersSelectActivity.O &= -2;
                            } else if (lp5Var.getUid() == -9223372036854775799L) {
                                usersSelectActivity.O &= -3;
                            } else if (lp5Var.getUid() == Long.MIN_VALUE) {
                                usersSelectActivity.O &= -5;
                            } else if (lp5Var.getUid() == -9223372036854775807L) {
                                usersSelectActivity.O &= -9;
                            }
                        } else if (lp5Var.getUid() == Long.MIN_VALUE) {
                            int i2 = usersSelectActivity.O;
                            int i3 = pq7.A5;
                            usersSelectActivity.O = i2 & (-2);
                        } else if (lp5Var.getUid() == -9223372036854775807L) {
                            int i4 = usersSelectActivity.O;
                            int i5 = pq7.A5;
                            usersSelectActivity.O = i4 & (-3);
                        } else if (lp5Var.getUid() == -9223372036854775806L) {
                            int i6 = usersSelectActivity.O;
                            int i7 = pq7.A5;
                            usersSelectActivity.O = i6 & (-5);
                        } else if (lp5Var.getUid() == -9223372036854775805L) {
                            int i8 = usersSelectActivity.O;
                            int i9 = pq7.A5;
                            usersSelectActivity.O = i8 & (-9);
                        } else if (lp5Var.getUid() == -9223372036854775804L) {
                            int i10 = usersSelectActivity.O;
                            int i11 = pq7.A5;
                            usersSelectActivity.O = i10 & (-17);
                        } else if (lp5Var.getUid() == -9223372036854775803L) {
                            int i12 = usersSelectActivity.O;
                            int i13 = pq7.A5;
                            usersSelectActivity.O = i12 & (-33);
                        } else if (lp5Var.getUid() == -9223372036854775802L) {
                            int i14 = usersSelectActivity.O;
                            int i15 = pq7.A5;
                            usersSelectActivity.O = i14 & (-65);
                        } else if (lp5Var.getUid() == -9223372036854775801L) {
                            int i16 = usersSelectActivity.O;
                            int i17 = pq7.A5;
                            usersSelectActivity.O = i16 & (-129);
                        }
                        usersSelectActivity.k0();
                        usersSelectActivity.h0();
                        return true;
                    }
                }
                return false;
        }
    }
}
