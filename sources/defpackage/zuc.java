package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class zuc extends msc {
    public final yuc e;

    public zuc(yuc yucVar) {
        this.e = yucVar;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.i(new bt1((byte) 17));
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        bvc.d(this.e, arrayList);
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131750466, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        bvc.b(this.e, zqcVar);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
