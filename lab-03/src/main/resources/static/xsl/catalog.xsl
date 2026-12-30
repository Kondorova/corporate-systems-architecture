<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/">
        <html lang="ru">
        <head>
            <meta charset="UTF-8"/>
            <title>Cosmetics Store — REST API</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    background: #f8f5f7;
                    color: #333;
                    margin: 0;
                }
                .container {
                    max-width: 1050px;
                    margin: 40px auto;
                    padding: 30px;
                    background: white;
                    border-radius: 12px;
                }
                h1 { color: #a34d78; }
                nav a {
                    display: inline-block;
                    padding: 10px 18px;
                    background: #a34d78;
                    color: white;
                    border-radius: 6px;
                    text-decoration: none;
                    margin-right: 10px;
                }
                table {
                    width: 100%;
                    border-collapse: collapse;
                    margin-top: 20px;
                }
                th, td {
                    padding: 12px;
                    border-bottom: 1px solid #ddd;
                    text-align: left;
                }
                th { background: #f5e8ef; }
                a { color: #a34d78; }
                .details {
                    background: #faf3f7;
                    padding: 20px;
                    border-radius: 8px;
                    margin-top: 20px;
                }
            </style>
        </head>
        <body>
        <div class="container">

            <h1>Cosmetics Store</h1>
            <p>RESTful веб-сервис магазина косметики</p>

            <nav>
                <a href="/api/products">Товары</a>
                <a href="/api/brands">Бренды</a>
            </nav>

            <xsl:choose>
                <xsl:when test="/products">
                    <h2>Каталог товаров</h2>
                    <table>
                        <tr>
                            <th>ID</th>
                            <th>Название</th>
                            <th>Бренд</th>
                            <th>Категория</th>
                            <th>Цена, ₽</th>
                            <th>Количество</th>
                        </tr>
                        <xsl:for-each select="/products/product">
                            <tr>
                                <td><xsl:value-of select="id"/></td>
                                <td>
                                    <a href="/api/products/{id}">
                                        <xsl:value-of select="name"/>
                                    </a>
                                </td>
                                <td>
                                    <a href="/api/brands/{brandId}">
                                        <xsl:value-of select="brandName"/>
                                    </a>
                                </td>
                                <td><xsl:value-of select="category"/></td>
                                <td><xsl:value-of select="price"/></td>
                                <td><xsl:value-of select="quantity"/></td>
                            </tr>
                        </xsl:for-each>
                    </table>
                </xsl:when>

                <xsl:when test="/brands">
                    <h2>Косметические бренды</h2>
                    <table>
                        <tr>
                            <th>ID</th>
                            <th>Название</th>
                            <th>Страна</th>
                            <th>Описание</th>
                        </tr>
                        <xsl:for-each select="/brands/brand">
                            <tr>
                                <td><xsl:value-of select="id"/></td>
                                <td>
                                    <a href="/api/brands/{id}">
                                        <xsl:value-of select="name"/>
                                    </a>
                                </td>
                                <td><xsl:value-of select="country"/></td>
                                <td><xsl:value-of select="description"/></td>
                            </tr>
                        </xsl:for-each>
                    </table>
                </xsl:when>

                <xsl:when test="/product">
                    <h2><xsl:value-of select="/product/name"/></h2>
                    <div class="details">
                        <p>
                            <b>Бренд: </b>
                            <a href="/api/brands/{/product/brandId}">
                                <xsl:value-of select="/product/brandName"/>
                            </a>
                        </p>
                        <p>
                            <b>Категория: </b>
                            <xsl:value-of select="/product/category"/>
                        </p>
                        <p>
                            <b>Цена: </b>
                            <xsl:value-of select="/product/price"/> ₽
                        </p>
                        <p>
                            <b>Количество: </b>
                            <xsl:value-of select="/product/quantity"/>
                        </p>
                    </div>
                    <p><a href="/api/products">Назад к товарам</a></p>
                </xsl:when>

                <xsl:when test="/brand">
                    <h2><xsl:value-of select="/brand/name"/></h2>
                    <div class="details">
                        <p>
                            <b>Страна: </b>
                            <xsl:value-of select="/brand/country"/>
                        </p>
                        <p>
                            <b>Описание: </b>
                            <xsl:value-of select="/brand/description"/>
                        </p>
                    </div>
                    <p><a href="/api/brands">Назад к брендам</a></p>
                </xsl:when>
            </xsl:choose>

        </div>
        </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
