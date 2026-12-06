package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z62 extends mre {
    public final byte a;
    public final Object b;
    public final Object c;

    public z62(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 0;
        this.b = objArr;
        this.c = objArr2;
    }

    @Override
    public final boolean a(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj)[i];
                Object obj4 = ((Object[]) obj2)[i2];
                if (obj3 != obj4 && (!(obj3 instanceof Integer) || !obj3.equals(obj4))) {
                    return false;
                }
                return true;
            case 1:
                if (((gm3) ((im3) obj2).O.get(i)).a != ((gm3) ((ArrayList) obj).get(i2)).a) {
                    return false;
                }
                return true;
            case 2:
            case 3:
                return true;
            case 4:
                return b(i, i2);
            case 5:
                return true;
            default:
                return false;
        }
    }

    @Override
    public final boolean b(int i, int i2) {
        TLRPC.TL_contact tL_contact;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof sw4) && (obj4 instanceof sw4)) {
                    sw4 sw4Var = (sw4) obj3;
                    sw4 sw4Var2 = (sw4) obj4;
                    if (sw4Var.a == sw4Var2.a && sw4Var.c == sw4Var2.c) {
                        return true;
                    }
                } else if (obj3 == obj4) {
                    return true;
                } else {
                    if ((obj3 instanceof Integer) && obj3.equals(obj4)) {
                        return true;
                    }
                }
                return false;
            case 1:
                gm3 gm3Var = (gm3) ((im3) obj).O.get(i);
                gm3 gm3Var2 = (gm3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = gm3Var.c;
                int i3 = gm3Var.a;
                int i4 = gm3Var2.a;
                TLRPC.Dialog dialog2 = gm3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && gm3Var.h == gm3Var2.h && gm3Var.f == gm3Var2.f && gm3Var.g == gm3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = gm3Var.d;
                        if (recentMeUrl != null && gm3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = gm3Var.e;
                        if (tL_contact2 != null && (tL_contact = gm3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (gm3Var.j == gm3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((g34) obj).n.get(i2));
            case 3:
                bg5 bg5Var = (bg5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= bg5Var.e.size()) {
                    return false;
                }
                return ((re2) arrayList.get(i)).equals(bg5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((xd9) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((r8a) obj).w0.get(i2));
            default:
                if (((b8c) ((ArrayList) obj2).get(i)).a() == ((b8c) ((a8c) obj).c.get(i2)).a()) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((ArrayList) this.b).size();
            case 2:
                return ((g34) obj).n.size();
            case 3:
                return ((bg5) obj).e.size();
            case 4:
                return ((xd9) obj).n.size();
            case 5:
                return ((r8a) obj).w0.size();
            default:
                return ((a8c) obj).c.size();
        }
    }

    @Override
    public final int d() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((im3) this.c).O.size();
            case 2:
                return ((ArrayList) obj).size();
            case 3:
                return ((ArrayList) obj).size();
            case 4:
                return ((ArrayList) obj).size();
            case 5:
                return ((ArrayList) obj).size();
            default:
                return ((ArrayList) obj).size();
        }
    }

    public z62(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
