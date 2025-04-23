package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 3 данных типа int
 */
public class Vector3i {

	/* Данные */

	/** Первые данные */
	public int x;
	/** Вторые данные */
	public int y;
	/** Третьи данные */
	public int z;

	/* Создание класса */

	/** Создаёт Vector3i */
	public Vector3i(){}
	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3i(float x){ Set(x) }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3i(float x, float y){ Set(x, y) }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(float x, float y, float z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3i(double x){ Set(x) }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3i(double x, double y){ Set(x, y) }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(double x, double y, double z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3i(int x){ Set(x) }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3i(int x, int y){ Set(x, y) }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(int x, int y, int z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3i(long x){ Set(x) }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3i(long x, long y){ Set(x, y) }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(long x, long y, long z){ Set(x, y, z) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(float v1){ this.x = (int)v1;this.y = (int)v1;this.z = (int)v1; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(float v1, float v2){ this.x = (int)v1; this.y = (int)v2;this.z = (int)v2; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(float v1, float v2, float v3){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(double v1){ this.x = (int)v1;this.y = (int)v1;this.z = (int)v1; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(double v1, double v2){ this.x = (int)v1; this.y = (int)v2;this.z = (int)v2; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(double v1, double v2, double v3){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(int v1){ this.x = v1;this.y = v1;this.z = v1; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(int v1, int v2){ this.x = v1; this.y = v2;this.z = v2; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(int v1, int v2, int v3){ this.x = v1; this.y = v2; this.z = v3; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(long v1){ this.x = (int)v1;this.y = (int)v1;this.z = (int)v1; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(long v1, long v2){ this.x = (int)v1; this.y = (int)v2;this.z = (int)v2; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(long v1, long v2, long v3){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3; return this; }

		/**
		 * Копирует данные из Vector2f в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector2f v){ Set((int)v.x, (int)v.y, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector3f v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
		/**
		 * Копирует данные из Vector4f в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector4f v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
		/**
		 * Копирует данные из Vector2d в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector2d v){ Set((int)v.x, (int)v.y, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector3d v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
		/**
		 * Копирует данные из Vector4d в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector4d v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
		/**
		 * Копирует данные из Vector2i в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector2i v){ Set(v.x, v.y, v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector3i v){ Set(v.x, v.y, v.z); return this; }
		/**
		 * Копирует данные из Vector4i в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector4i v){ Set(v.x, v.y, v.z); return this; }
		/**
		 * Копирует данные из Vector2l в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector2l v){ Set((int)v.x, (int)v.y, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector3l v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
		/**
		 * Копирует данные из Vector4l в Vector3i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3i Set(Vector4l v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
}