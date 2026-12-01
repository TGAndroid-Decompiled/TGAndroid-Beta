package org.telegram.utils.twidget;
public final class g implements r5d, q5d {
    public final Object a;

    public g(Object obj) {
        this.a = obj;
    }

    @Override
    public final void a(byte[] bArr) {
        WidgetEngineBackend.k((WidgetEngineBackend) this.a, bArr);
    }

    @Override
    public final void mo20run() {
        WidgetEngineBackend.m((r5d) this.a);
    }
}
