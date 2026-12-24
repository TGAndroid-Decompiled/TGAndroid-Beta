package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
public final class zr implements fs, DialogInterface.OnClickListener {
    public ff a;
    public as b;
    public CharSequence c;
    public final gs d;

    public zr(gs gsVar) {
        this.d = gsVar;
    }

    @Override
    public final boolean a() {
        ff ffVar = this.a;
        if (ffVar != null) {
            return ffVar.isShowing();
        }
        return false;
    }

    @Override
    public final int b() {
        return 0;
    }

    @Override
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void dismiss() {
        ff ffVar = this.a;
        if (ffVar != null) {
            ffVar.dismiss();
            this.a = null;
        }
    }

    @Override
    public final CharSequence e() {
        return this.c;
    }

    @Override
    public final Drawable f() {
        return null;
    }

    @Override
    public final void h(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override
    public final void j(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        gs gsVar = this.d;
        re reVar = new re(gsVar.getPopupContext());
        ce ceVar = (ce) reVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            ceVar.d = charSequence;
        }
        as asVar = this.b;
        int selectedItemPosition = gsVar.getSelectedItemPosition();
        ceVar.i = asVar;
        ceVar.j = this;
        ceVar.m = selectedItemPosition;
        ceVar.l = true;
        ff g0 = reVar.g0();
        this.a = g0;
        AlertController$RecycleListView alertController$RecycleListView = g0.f.e;
        xr.d(alertController$RecycleListView, i);
        xr.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override
    public final int n() {
        return 0;
    }

    @Override
    public final void o(ListAdapter listAdapter) {
        this.b = (as) listAdapter;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        gs gsVar = this.d;
        gsVar.setSelection(i);
        if (gsVar.getOnItemClickListener() != null) {
            gsVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
