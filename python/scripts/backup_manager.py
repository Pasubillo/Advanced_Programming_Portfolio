import sqlite3
from tempfile import TemporaryDirectory
from pathlib import Path

with TemporaryDirectory() as folder:
    with sqlite3.connect(Path(folder)/'source.db') as source, sqlite3.connect(Path(folder)/'backup.db') as target:
        source.execute('create table records(id integer)');source.execute('insert into records values (42)');source.commit()
        source.backup(target)
        assert target.execute('select id from records').fetchone()==(42,)
