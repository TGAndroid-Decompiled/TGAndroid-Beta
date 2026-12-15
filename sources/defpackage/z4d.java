package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z4d implements jo3, vd {
    public final b5d a;

    public z4d(b5d b5dVar) {
        this.a = b5dVar;
    }

    @Override
    public final void a(to6 to6Var, ArrayList arrayList) {
        b5d b5dVar = this.a;
        ArrayList arrayList2 = b5dVar.s;
        if (!b5dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ko3 ko3Var = (ko3) obj;
                TLObject tLObject = ko3Var.a;
                if ((tLObject instanceof TLRPC.User) && b5d.f0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) ko3Var.a);
                }
            }
            za zaVar = b5dVar.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        b5d b5dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            b5dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
