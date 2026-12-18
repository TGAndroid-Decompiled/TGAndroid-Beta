package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class wud extends Fragment implements cf6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final cu8 a = new cu8();

    @Override
    public final void a(String str, ye6 ye6Var) {
        this.a.a(str, ye6Var);
    }

    @Override
    public final ye6 b(Class cls, String str) {
        return (ye6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (ye6 ye6Var : ((Map) this.a.b).values()) {
            ye6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (ye6 ye6Var : ((Map) this.a.b).values()) {
            ye6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        cu8 cu8Var = this.a;
        cu8Var.a = (byte) 5;
        for (ye6 ye6Var : ((Map) cu8Var.b).values()) {
            ye6Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        cu8 cu8Var = this.a;
        cu8Var.a = (byte) 3;
        for (ye6 ye6Var : ((Map) cu8Var.b).values()) {
            ye6Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        cu8 cu8Var = this.a;
        cu8Var.a = (byte) 2;
        for (ye6 ye6Var : ((Map) cu8Var.b).values()) {
            ye6Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        cu8 cu8Var = this.a;
        cu8Var.a = (byte) 4;
        for (ye6 ye6Var : ((Map) cu8Var.b).values()) {
            ye6Var.onStop();
        }
    }
}
