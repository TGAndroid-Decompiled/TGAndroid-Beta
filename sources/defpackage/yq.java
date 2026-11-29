package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
public final class yq implements er, DialogInterface.OnClickListener {
    public je a;
    public zq b;
    public CharSequence c;
    public final fr d;

    public yq(fr frVar) {
        this.d = frVar;
    }

    @Override
    public final boolean a() {
        je jeVar = this.a;
        if (jeVar != null) {
            return jeVar.isShowing();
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
        je jeVar = this.a;
        if (jeVar != null) {
            jeVar.dismiss();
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
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void l(int i, int i2) {
        if (this.b == null) {
            return;
        }
        fr frVar = this.d;
        ee eeVar = new ee(frVar.getPopupContext(), (byte) 0);
        qd qdVar = (qd) eeVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            qdVar.d = charSequence;
        }
        zq zqVar = this.b;
        int selectedItemPosition = frVar.getSelectedItemPosition();
        qdVar.i = zqVar;
        qdVar.j = this;
        qdVar.m = selectedItemPosition;
        qdVar.l = true;
        je a0 = eeVar.a0();
        this.a = a0;
        AlertController$RecycleListView alertController$RecycleListView = a0.f.e;
        wq.d(alertController$RecycleListView, i);
        wq.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override
    public final int m() {
        return 0;
    }

    @Override
    public final void n(ListAdapter listAdapter) {
        this.b = (zq) listAdapter;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        fr frVar = this.d;
        frVar.setSelection(i);
        if (frVar.getOnItemClickListener() != null) {
            frVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
