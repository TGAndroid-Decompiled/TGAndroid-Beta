package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yv2 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Serializable h;
    public final Serializable i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Cloneable m;

    public yv2(pw2 pw2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, TLRPC.TL_contacts_importContacts tL_contacts_importContacts, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = pw2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = tL_contacts_importContacts;
        this.c = i;
        this.g = hashMap3;
        this.b = z;
        this.h = hashMap4;
        this.m = arrayList;
        this.i = hashMap5;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pw2 pw2Var;
        int i;
        boolean z;
        int i2;
        switch (this.a) {
            case 0:
                pw2 pw2Var2 = (pw2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                int i3 = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z2 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z3 = true;
                pw2Var2.n0++;
                if (tL_error == null) {
                    if (r11.a) {
                        ae4.b("contacts imported");
                    }
                    TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) tLObject;
                    if (!tL_contacts_importedContacts.retry_contacts.isEmpty()) {
                        int i4 = 0;
                        while (i4 < tL_contacts_importedContacts.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) tL_contacts_importedContacts.retry_contacts.get(i4).longValue()));
                            i4++;
                            z3 = z3;
                        }
                        z = z3;
                        i2 = 0;
                        zArr[0] = z;
                        if (r11.a) {
                            ae4.b("result has retry contacts");
                        }
                    } else {
                        z = true;
                        i2 = 0;
                    }
                    for (int i5 = i2; i5 < tL_contacts_importedContacts.popular_invites.size(); i5++) {
                        TLRPC.TL_popularContact tL_popularContact = tL_contacts_importedContacts.popular_invites.get(i5);
                        mw2 mw2Var = (mw2) hashMap2.get(sparseArray.get((int) tL_popularContact.client_id));
                        if (mw2Var != null) {
                            mw2Var.l = tL_popularContact.importers;
                        }
                    }
                    boolean z4 = z;
                    pw2Var2.getMessagesStorage().n1(tL_contacts_importedContacts.users, null, z4, z4);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = i2; i6 < tL_contacts_importedContacts.imported.size(); i6++) {
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = tL_contacts_importedContacts.imported.get(i6).user_id;
                        arrayList2.add(tL_contact);
                    }
                    pw2Var = pw2Var2;
                    gl.d3(new ew2((byte) 0, 2, arrayList2, pw2Var, tL_contacts_importedContacts.users));
                    i = i2;
                } else {
                    pw2Var = pw2Var2;
                    int i7 = 0;
                    int i8 = 0;
                    for (TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.l; i8 < tL_contacts_importContacts.contacts.size(); tL_contacts_importContacts = tL_contacts_importContacts) {
                        hashMap.remove(sparseArray.get((int) tL_contacts_importContacts.contacts.get(i8).client_id));
                        i8++;
                        i7 = i7;
                    }
                    i = i7;
                    zArr[i] = true;
                    if (r11.a) {
                        mm9.r(tL_error.text, new StringBuilder("import contacts error "));
                    }
                }
                if (pw2Var.n0 == i3) {
                    if (!hashMap.isEmpty()) {
                        boolean z5 = i;
                        pw2Var.getMessagesStorage().a1(hashMap, z5, z5);
                    }
                    Utilities.d.c(new st6(pw2Var, hashMap3, hashMap2, z2, hashMap4, arrayList, hashMap5, zArr));
                    return;
                }
                return;
            default:
                int i9 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.C1;
                gl.d3(new m36((LaunchActivity) this.d, (uj5) this.e, tLObject, this.b, (Long) this.f, (x01) this.g, (Long) this.h, (Integer) this.i, (Integer) this.j, (byte[]) this.k, (e) this.l, i9, bundle));
                return;
        }
    }

    public yv2(LaunchActivity launchActivity, uj5 uj5Var, boolean z, Long l, x01 x01Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = uj5Var;
        this.b = z;
        this.f = l;
        this.g = x01Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
