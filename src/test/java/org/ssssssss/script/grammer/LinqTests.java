package org.ssssssss.script.grammer;

import org.junit.Assert;
import org.junit.Test;
import org.ssssssss.script.BaseTest;

public class LinqTests extends BaseTest {

	@Test
	public void linq_1() {
		execute("grammar/linq/linq_1.ms");
	}

	@Test
	public void linq_2() {
		execute("grammar/linq/linq_2.ms");
	}

	@Test
	public void linq_3() {
		Assert.assertEquals("[{a=1, b=2, c=3}]", execute("grammar/linq/linq_3.ms"));
	}

	@Test
	public void linq_4() {
		Assert.assertEquals("[{sex=0, name=小明}]", execute("grammar/linq/linq_4.ms"));
	}

	@Test
	public void linq_5() {
		Assert.assertEquals("{sex=0, name=小明}", execute("grammar/linq/linq_5.ms"));
	}

	@Test
	public void linq_6() {
		Assert.assertEquals("[{sex=1, name=小花}]", execute("grammar/linq/linq_6.ms"));
	}

	@Test
	public void linq_7() {
		Assert.assertEquals("[{id=100, group_name=组1, names=A,B}, {id=101, group_name=组2, names=C}]", execute("grammar/linq/linq_7.ms"));
	}

	@Test
	public void linq_8() {
		execute("grammar/linq/linq_8.ms");
	}
}
